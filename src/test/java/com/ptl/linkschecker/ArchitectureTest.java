package com.ptl.linkschecker;

import static org.assertj.core.api.Assertions.assertThat;

import com.enofex.taikai.Taikai;
import com.enofex.taikai.checks.RequiredFilesCheck;
import com.enofex.taikai.core.ClassCriteria;
import com.enofex.taikai.core.FieldCriteria;
import com.enofex.taikai.exports.AgentsMarkdownExport;
import com.enofex.taikai.java.ImportPatterns;
import com.enofex.taikai.spring.BootConfigurer;
import com.tngtech.archunit.core.domain.JavaModifier;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;
import org.slf4j.Logger;

class ArchitectureTest {

    @TestFactory
    Stream<DynamicTest> shouldFulfillConstraints() {
        return taikai().dynamicTests();
    }

    @Test
    void shouldExportArchitectureRules() {
        taikai().export();
        assertThat(Path.of("ARCHITECTURE.md")).exists();
    }

    private static Taikai taikai() {
        return Taikai.builder()
                .namespace("com.ptl.linkschecker")
                .failOnEmpty(true)
                .java(java -> java
                        .noUsageOfDeprecatedAPIs()
                        .noUsageOfSystemOutOrErr()
                        .fieldsShouldNotBePublic()
                        .fieldsShouldHaveModifiers(FieldCriteria.nameMatching("^[A-Z][A-Z0-9_]*$"),
                                List.of(JavaModifier.STATIC, JavaModifier.FINAL))
                        .finalClassesShouldNotHaveProtectedMembers()
                        .methodsShouldNotDeclareGenericExceptions()
                        .utilityClassesShouldBeFinalAndHavePrivateConstructor()
                        .classesShouldImplementHashCodeAndEquals()
                        .classesShouldResideInPackage("com.ptl.linkschecker..")
                        .imports(imports -> imports
                                .shouldHaveNoCycles()
                                .shouldNotImport(ClassCriteria.inPackage("..internal.."))
                                .shouldNotImport(ImportPatterns.shaded()))
                        .naming(naming -> naming
                                .packagesShouldMatchDefault()
                                .classesShouldNotMatch(".*Impl")
                                .constantsShouldFollowConventions(List.of("serialVersionUID", "log"))
                                .booleanMethodsShouldStartWith()))
                .logging(logging -> logging
                        .loggersShouldFollowConventions(Logger.class, "log", List.of(JavaModifier.PRIVATE, JavaModifier.FINAL)))
                .metrics(metrics -> metrics
                        .classesShouldNotExceedMaxDependencies(15)
                        .methodsShouldNotExceedMaxParameters(6)
                        .packagesShouldNotExceedMaxClasses(10)
                        .packagesShouldNotExceedMaxDependencies(6))
                .test(test -> test
                        .junit(junit -> junit
                                .classesShouldEndWithTest()
                                .classesShouldBePackagePrivate(ClassCriteria.nameMatching(".*Test"))
                                .classesShouldNotBeAnnotatedWithDisabled()
                                .methodsShouldBePackagePrivate()
                                .methodsShouldNotBeAnnotatedWithDisabled()
                                .methodsShouldContainAssertionsOrVerifications()
                                .testsShouldBeExecutable()))
                .spring(spring -> spring
                        .noAutowiredFields()
                        .noInjectionIntoStaticFields()
                        .noSelfInvocationOfProxiedMethods()
                        .boot(BootConfigurer::applicationClassShouldResideInPackage)
                        .configurations(configurations -> configurations
                                .namesShouldMatch(".*(Config|Configuration)"))
                        .properties(properties -> properties
                                .namesShouldEndWithProperties()
                                .shouldBeRecords()
                                .shouldBeAnnotatedWithConfigurationProperties()))
                .discoverChecks(checks -> checks
                        .configure(RequiredFilesCheck.class, RequiredFilesCheck.files("README.md", "LICENSE")))
                .discoverExports(exports -> exports
                        .configure(AgentsMarkdownExport.class, AgentsMarkdownExport.file("ARCHITECTURE.md")))
                .build();
    }
}