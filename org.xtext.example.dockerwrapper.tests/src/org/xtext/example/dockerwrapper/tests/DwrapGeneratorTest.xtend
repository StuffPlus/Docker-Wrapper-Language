package org.xtext.example.dockerwrapper.tests

import com.google.inject.Inject
import org.eclipse.xtext.testing.InjectWith
import org.eclipse.xtext.testing.extensions.InjectionExtension
import org.eclipse.xtext.testing.util.ParseHelper
import org.eclipse.xtext.generator.InMemoryFileSystemAccess
import org.eclipse.xtext.generator.GeneratorContext
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.^extension.ExtendWith
import org.xtext.example.dockerwrapper.generator.DwrapGenerator
import org.xtext.example.dockerwrapper.dwrap.Architecture

@ExtendWith(InjectionExtension)
@InjectWith(DwrapInjectorProvider)
class DwrapGeneratorTest {

	@Inject ParseHelper<Architecture> parseHelper
	@Inject DwrapGenerator generator

	def assertGenerates(CharSequence input, CharSequence expectedOutput) {
		val model = parseHelper.parse(input)
		Assertions.assertNotNull(model)
		Assertions.assertTrue(model.eResource.errors.isEmpty, "Model has parse errors")
		
		val fsa = new InMemoryFileSystemAccess()
		generator.doGenerate(model.eResource, fsa, new GeneratorContext())
		
		val generatedFiles = fsa.textFiles
		Assertions.assertEquals(1, generatedFiles.size(), "Expected exactly one generated file")
		
		val generatedContent = generatedFiles.values.head.toString
		
		// Remove empty lines and normalize whitespace for robust comparison
		val normalizedExpected = expectedOutput.toString.replaceAll("(?m)^\\s+$", "").trim()
		val normalizedGenerated = generatedContent.replaceAll("(?m)^\\s+$", "").trim()
		
		Assertions.assertEquals(normalizedExpected, normalizedGenerated)
	}

	@Test
	def void testGenerator() {
		'''
			Service Backend type: NodeApp version: "1.0" exposing port: 8080
			Service Database type: MySQL exposing port: 3306
			Backend depends on Database .
			Backend maps to host port 80
			Backend env DEBUG = "true"
			Database mounts "./data" to "/var/lib/mysql"
			Backend replicas 3
		'''.assertGenerates('''
			version: '3'
			services:
			  backend:
			    image: nodeapp:1.0
			    ports:
			      - "80:8080"
			    environment:
			      - DEBUG="true"
			    deploy:
			      replicas: 3
			    depends_on:
			      - database
			  database:
			    image: mysql
			    volumes:
			      - "./data:/var/lib/mysql"
		''')
	}

	@Test
	def void testGeneratorMinimalService() {
		'''
			Service Simple type: Nginx exposing port: 80
		'''.assertGenerates('''
			version: '3'
			services:
			  simple:
			    image: nginx
		''')
	}

	@Test
	def void testGeneratorMultipleServicesNoExtras() {
		'''
			Service A type: Alpine exposing port: 80
			Service B type: Ubuntu exposing port: 80
		'''.assertGenerates('''
			version: '3'
			services:
			  a:
			    image: alpine
			  b:
			    image: ubuntu
		''')
	}
}