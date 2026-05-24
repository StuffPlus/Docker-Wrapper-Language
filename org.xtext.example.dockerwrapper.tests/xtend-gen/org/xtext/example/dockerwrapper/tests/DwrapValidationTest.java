package org.xtext.example.dockerwrapper.tests;

import com.google.inject.Inject;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.testing.InjectWith;
import org.eclipse.xtext.testing.extensions.InjectionExtension;
import org.eclipse.xtext.testing.util.ParseHelper;
import org.eclipse.xtext.testing.validation.ValidationTestHelper;
import org.eclipse.xtext.xbase.lib.Exceptions;
import org.eclipse.xtext.xbase.lib.Extension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.xtext.example.dockerwrapper.dwrap.Architecture;
import org.xtext.example.dockerwrapper.dwrap.DwrapPackage;

@ExtendWith(InjectionExtension.class)
@InjectWith(DwrapInjectorProvider.class)
@SuppressWarnings("all")
public class DwrapValidationTest {
  @Inject
  @Extension
  private ParseHelper<Architecture> _parseHelper;

  @Inject
  @Extension
  private ValidationTestHelper _validationTestHelper;

  @Test
  public void testServiceUniqueness() {
    try {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("Service DB1 type: MySQL exposing port: 3306");
      _builder.newLine();
      _builder.append("Service DB1 type: Postgres exposing port: 5432");
      _builder.newLine();
      this._validationTestHelper.assertError(this._parseHelper.parse(_builder), 
        DwrapPackage.eINSTANCE.getService(), 
        null, 
        "Service names must be unique");
    } catch (Throwable _e) {
      throw Exceptions.sneakyThrow(_e);
    }
  }

  @Test
  public void testHostPortUniqueness() {
    try {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("Service S1 type: Web exposing port: 80");
      _builder.newLine();
      _builder.append("Service S2 type: Web exposing port: 80");
      _builder.newLine();
      _builder.append("S1 maps to host port 8080");
      _builder.newLine();
      _builder.append("S2 maps to host port 8080");
      _builder.newLine();
      this._validationTestHelper.assertError(this._parseHelper.parse(_builder), 
        DwrapPackage.eINSTANCE.getMapping(), 
        null, 
        "Host port 8080 is already in use");
    } catch (Throwable _e) {
      throw Exceptions.sneakyThrow(_e);
    }
  }

  @Test
  public void testCyclicDependency() {
    try {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("Service S1 type: Web exposing port: 80");
      _builder.newLine();
      _builder.append("Service S2 type: Web exposing port: 81");
      _builder.newLine();
      _builder.append("S1 depends on S2 .");
      _builder.newLine();
      _builder.append("S2 depends on S1 .");
      _builder.newLine();
      this._validationTestHelper.assertError(this._parseHelper.parse(_builder), 
        DwrapPackage.eINSTANCE.getDependency(), 
        null, 
        "Cyclic dependency detected involving S1");
    } catch (Throwable _e) {
      throw Exceptions.sneakyThrow(_e);
    }
  }

  @Test
  public void testReachabilityWarning() {
    try {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("Service S1 type: Web exposing port: 80");
      _builder.newLine();
      this._validationTestHelper.assertWarning(this._parseHelper.parse(_builder), 
        DwrapPackage.eINSTANCE.getService(), 
        null, 
        "Service S1 is not connected to any other service or port mapping");
    } catch (Throwable _e) {
      throw Exceptions.sneakyThrow(_e);
    }
  }

  @Test
  public void testDuplicateVariables() {
    try {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("Service S1 type: Web exposing port: 80");
      _builder.newLine();
      _builder.append("S1 maps to host port 8080");
      _builder.newLine();
      _builder.append("S1 env DEBUG = \"true\"");
      _builder.newLine();
      _builder.append("S1 env DEBUG = \"false\"");
      _builder.newLine();
      this._validationTestHelper.assertError(this._parseHelper.parse(_builder), 
        DwrapPackage.eINSTANCE.getEnvironmentVariable(), 
        null, 
        "Duplicate environment variable DEBUG for service S1");
    } catch (Throwable _e) {
      throw Exceptions.sneakyThrow(_e);
    }
  }

  @Test
  public void testDuplicateMountPaths() {
    try {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("Service S1 type: Web exposing port: 80");
      _builder.newLine();
      _builder.append("S1 maps to host port 8080");
      _builder.newLine();
      _builder.append("S1 mounts \"./data\" to \"/var/lib\"");
      _builder.newLine();
      _builder.append("S1 mounts \"./data2\" to \"/var/lib\"");
      _builder.newLine();
      this._validationTestHelper.assertError(this._parseHelper.parse(_builder), 
        DwrapPackage.eINSTANCE.getVolume(), 
        null, 
        "Duplicate mount path /var/lib for service S1");
    } catch (Throwable _e) {
      throw Exceptions.sneakyThrow(_e);
    }
  }
}
