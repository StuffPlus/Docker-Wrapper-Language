package org.xtext.example.dockerwrapper.tests

import com.google.inject.Inject
import org.eclipse.xtext.testing.InjectWith
import org.eclipse.xtext.testing.extensions.InjectionExtension
import org.eclipse.xtext.testing.util.ParseHelper
import org.eclipse.xtext.testing.validation.ValidationTestHelper
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.^extension.ExtendWith
import org.xtext.example.dockerwrapper.dwrap.Architecture
import org.xtext.example.dockerwrapper.dwrap.DwrapPackage

@ExtendWith(InjectionExtension)
@InjectWith(DwrapInjectorProvider)
class DwrapValidationTest {

	@Inject extension ParseHelper<Architecture>
	@Inject extension ValidationTestHelper

	@Test
	def void testServiceUniqueness() {
		'''
			Service DB1 type: MySQL exposing port: 3306
			Service DB1 type: Postgres exposing port: 5432
		'''.parse.assertError(
			DwrapPackage.eINSTANCE.service,
			null,
			"Service names must be unique"
		)
	}

	@Test
	def void testHostPortUniqueness() {
		'''
			Service S1 type: Web exposing port: 80
			Service S2 type: Web exposing port: 80
			S1 maps to host port 8080
			S2 maps to host port 8080
		'''.parse.assertError(
			DwrapPackage.eINSTANCE.mapping,
			null,
			"Host port 8080 is already in use"
		)
	}

	@Test
	def void testCyclicDependency() {
		'''
			Service S1 type: Web exposing port: 80
			Service S2 type: Web exposing port: 81
			S1 depends on S2 .
			S2 depends on S1 .
		'''.parse.assertError(
			DwrapPackage.eINSTANCE.dependency,
			null, // We don't have unique error codes defined in the validator, so we just check the message substring or omit the code
			"Cyclic dependency detected involving S1"
		)
	}
	
	@Test
	def void testReachabilityWarning() {
		'''
			Service S1 type: Web exposing port: 80
		'''.parse.assertWarning(
			DwrapPackage.eINSTANCE.service,
			null,
			"Service S1 is not connected to any other service or port mapping"
		)
	}

	@Test
	def void testDuplicateVariables() {
		'''
			Service S1 type: Web exposing port: 80
			S1 maps to host port 8080
			S1 env DEBUG = "true"
			S1 env DEBUG = "false"
		'''.parse.assertError(
			DwrapPackage.eINSTANCE.environmentVariable,
			null,
			"Duplicate environment variable DEBUG for service S1"
		)
	}

	@Test
	def void testDuplicateMountPaths() {
		'''
			Service S1 type: Web exposing port: 80
			S1 maps to host port 8080
			S1 mounts "./data" to "/var/lib"
			S1 mounts "./data2" to "/var/lib"
		'''.parse.assertError(
			DwrapPackage.eINSTANCE.volume,
			null,
			"Duplicate mount path /var/lib for service S1"
		)
	}
}