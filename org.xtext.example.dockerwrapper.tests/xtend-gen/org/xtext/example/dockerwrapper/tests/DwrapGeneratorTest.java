package org.xtext.example.dockerwrapper.tests;

import com.google.inject.Inject;
import java.util.Map;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.generator.GeneratorContext;
import org.eclipse.xtext.generator.InMemoryFileSystemAccess;
import org.eclipse.xtext.testing.InjectWith;
import org.eclipse.xtext.testing.extensions.InjectionExtension;
import org.eclipse.xtext.testing.util.ParseHelper;
import org.eclipse.xtext.xbase.lib.Exceptions;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.xtext.example.dockerwrapper.dwrap.Architecture;
import org.xtext.example.dockerwrapper.generator.DwrapGenerator;

@ExtendWith(InjectionExtension.class)
@InjectWith(DwrapInjectorProvider.class)
@SuppressWarnings("all")
public class DwrapGeneratorTest {
  @Inject
  private ParseHelper<Architecture> parseHelper;

  @Inject
  private DwrapGenerator generator;

  public void assertGenerates(final CharSequence input, final CharSequence expectedOutput) {
    try {
      final Architecture model = this.parseHelper.parse(input);
      Assertions.assertNotNull(model);
      Assertions.assertTrue(model.eResource().getErrors().isEmpty(), "Model has parse errors");
      final InMemoryFileSystemAccess fsa = new InMemoryFileSystemAccess();
      Resource _eResource = model.eResource();
      GeneratorContext _generatorContext = new GeneratorContext();
      this.generator.doGenerate(_eResource, fsa, _generatorContext);
      final Map<String, CharSequence> generatedFiles = fsa.getTextFiles();
      Assertions.assertEquals(1, generatedFiles.size(), "Expected exactly one generated file");
      final String generatedContent = IterableExtensions.<CharSequence>head(generatedFiles.values()).toString();
      final String normalizedExpected = expectedOutput.toString().replaceAll("(?m)^\\s+$", "").trim();
      final String normalizedGenerated = generatedContent.replaceAll("(?m)^\\s+$", "").trim();
      Assertions.assertEquals(normalizedExpected, normalizedGenerated);
    } catch (Throwable _e) {
      throw Exceptions.sneakyThrow(_e);
    }
  }

  @Test
  public void testGenerator() {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Service Backend type: NodeApp version: \"1.0\" exposing port: 8080");
    _builder.newLine();
    _builder.append("Service Database type: MySQL exposing port: 3306");
    _builder.newLine();
    _builder.append("Backend depends on Database .");
    _builder.newLine();
    _builder.append("Backend maps to host port 80");
    _builder.newLine();
    _builder.append("Backend env DEBUG = \"true\"");
    _builder.newLine();
    _builder.append("Database mounts \"./data\" to \"/var/lib/mysql\"");
    _builder.newLine();
    _builder.append("Backend replicas 3");
    _builder.newLine();
    StringConcatenation _builder_1 = new StringConcatenation();
    _builder_1.append("version: \'3\'");
    _builder_1.newLine();
    _builder_1.append("services:");
    _builder_1.newLine();
    _builder_1.append("  ");
    _builder_1.append("backend:");
    _builder_1.newLine();
    _builder_1.append("    ");
    _builder_1.append("image: nodeapp:1.0");
    _builder_1.newLine();
    _builder_1.append("    ");
    _builder_1.append("ports:");
    _builder_1.newLine();
    _builder_1.append("      ");
    _builder_1.append("- \"80:8080\"");
    _builder_1.newLine();
    _builder_1.append("    ");
    _builder_1.append("environment:");
    _builder_1.newLine();
    _builder_1.append("      ");
    _builder_1.append("- DEBUG=\"true\"");
    _builder_1.newLine();
    _builder_1.append("    ");
    _builder_1.append("deploy:");
    _builder_1.newLine();
    _builder_1.append("      ");
    _builder_1.append("replicas: 3");
    _builder_1.newLine();
    _builder_1.append("    ");
    _builder_1.append("depends_on:");
    _builder_1.newLine();
    _builder_1.append("      ");
    _builder_1.append("- database");
    _builder_1.newLine();
    _builder_1.append("  ");
    _builder_1.append("database:");
    _builder_1.newLine();
    _builder_1.append("    ");
    _builder_1.append("image: mysql");
    _builder_1.newLine();
    _builder_1.append("    ");
    _builder_1.append("volumes:");
    _builder_1.newLine();
    _builder_1.append("      ");
    _builder_1.append("- \"./data:/var/lib/mysql\"");
    _builder_1.newLine();
    this.assertGenerates(_builder, _builder_1);
  }

  @Test
  public void testGeneratorMinimalService() {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Service Simple type: Nginx exposing port: 80");
    _builder.newLine();
    StringConcatenation _builder_1 = new StringConcatenation();
    _builder_1.append("version: \'3\'");
    _builder_1.newLine();
    _builder_1.append("services:");
    _builder_1.newLine();
    _builder_1.append("  ");
    _builder_1.append("simple:");
    _builder_1.newLine();
    _builder_1.append("    ");
    _builder_1.append("image: nginx");
    _builder_1.newLine();
    this.assertGenerates(_builder, _builder_1);
  }

  @Test
  public void testGeneratorMultipleServicesNoExtras() {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Service A type: Alpine exposing port: 80");
    _builder.newLine();
    _builder.append("Service B type: Ubuntu exposing port: 80");
    _builder.newLine();
    StringConcatenation _builder_1 = new StringConcatenation();
    _builder_1.append("version: \'3\'");
    _builder_1.newLine();
    _builder_1.append("services:");
    _builder_1.newLine();
    _builder_1.append("  ");
    _builder_1.append("a:");
    _builder_1.newLine();
    _builder_1.append("    ");
    _builder_1.append("image: alpine");
    _builder_1.newLine();
    _builder_1.append("  ");
    _builder_1.append("b:");
    _builder_1.newLine();
    _builder_1.append("    ");
    _builder_1.append("image: ubuntu");
    _builder_1.newLine();
    this.assertGenerates(_builder, _builder_1);
  }
}
