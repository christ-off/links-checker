# Architecture Rules

The architecture test enforces these rules for `com.ptl.linkschecker`, so code that breaks one of them fails the build.

- Classes should not use deprecated APIs
- Classes should not use System.out or System.err
- Fields should not be public unless they are static
- Fields with names matching ^[A-Z][A-Z0-9_]*$ should have all of these modifiers STATIC, FINAL
- Final classes should not have protected members
- Methods should not declare generic Exception or RuntimeException
- Utility classes should be final and have only private constructors
- Classes should implement hashCode and equals
- Classes should reside in package com.ptl.linkschecker..
- Namespace com.ptl.linkschecker should be free of cycles
- No classes should import classes in package ..internal..
- No classes should import classes in package ..shaded..
- Packages should have names matching ^[a-z_]+(\.[a-z_][a-z0-9_]*)*$
- Classes should not have names matching .*Impl
- Constants should follow constant naming conventions
- Methods returning boolean or Boolean should start with one of [is, has, can, should]
- Loggers of type org.slf4j.Logger should have names matching log and all of these modifiers PRIVATE, FINAL
- Classes should not depend on more than 15 classes
- Methods should not have more than 6 parameters
- Packages should not contain more than 10 classes
- Packages should not depend on more than 6 packages
- Classes containing methods annotated with org.junit.jupiter.api.Test or org.junit.jupiter.params.ParameterizedTest should have names matching .+Test
- Classes with names matching .*Test should be package-private
- Classes should not be annotated with org.junit.jupiter.api.Disabled
- Methods annotated with org.junit.jupiter.api.Test or org.junit.jupiter.params.ParameterizedTest should be package-private
- Methods should not be annotated with org.junit.jupiter.api.Disabled
- Methods annotated with org.junit.jupiter.api.Test or org.junit.jupiter.params.ParameterizedTest should contain assertions or verifications
- Test classes and methods should be executable by JUnit
- No fields should be annotated with org.springframework.beans.factory.annotation.Autowired, use constructor injection
- No static fields or methods should be annotated with org.springframework.beans.factory.annotation.Autowired or org.springframework.beans.factory.annotation.Value or jakarta.inject.Inject or javax.inject.Inject, Spring does not inject into static members
- Methods annotated with org.springframework.transaction.annotation.Transactional or jakarta.transaction.Transactional or org.springframework.scheduling.annotation.Async or org.springframework.cache.annotation.Cacheable or org.springframework.cache.annotation.CacheEvict or org.springframework.cache.annotation.CachePut or org.springframework.cache.annotation.Caching or javax.cache.annotation.CacheResult or javax.cache.annotation.CachePut or javax.cache.annotation.CacheRemove or javax.cache.annotation.CacheRemoveAll or org.springframework.security.access.prepost.PreAuthorize or org.springframework.security.access.prepost.PostAuthorize or org.springframework.security.access.prepost.PreFilter or org.springframework.security.access.prepost.PostFilter or org.springframework.security.access.annotation.Secured or jakarta.annotation.security.RolesAllowed or jakarta.annotation.security.DenyAll or org.springframework.retry.annotation.Retryable or org.springframework.resilience.annotation.Retryable or org.springframework.resilience.annotation.ConcurrencyLimit should not be self-invoked, the call bypasses Spring's proxy and the annotation has no effect
- Classes annotated with org.springframework.boot.autoconfigure.SpringBootApplication should reside in package com.ptl.linkschecker
- Configurations should have names matching .*(Config|Configuration)
- Properties should have names matching .+Properties
- Configuration properties annotated with org.springframework.boot.context.properties.ConfigurationProperties should be records
- Configuration properties with names matching .+Properties should be annotated with org.springframework.boot.context.properties.ConfigurationProperties
