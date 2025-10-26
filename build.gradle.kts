plugins {
    java
    application
    id("com.diffplug.spotless") version "8.0.0"
}

group = "com.joaonmatos"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.fasterxml.jackson.core:jackson-databind:2.20.0")
    implementation("software.amazon.awssdk:ses:2.36.2")
    implementation("org.slf4j:slf4j-api:2.0.17")
    runtimeOnly(platform("org.apache.logging.log4j:log4j-bom:2.25.2"))
    runtimeOnly("org.apache.logging.log4j:log4j-core")
    runtimeOnly("org.apache.logging.log4j:log4j-slf4j2-impl")
}

application {
    mainClass = "Main"
}

spotless {
    kotlinGradle {
        ktlint()
        endWithNewline()
    }
    java {
        importOrder()
        removeUnusedImports()
        forbidWildcardImports()
        cleanthat()
        palantirJavaFormat()
        formatAnnotations()
        endWithNewline()
    }
}

tasks {
    spotlessCheck {
        dependsOn(spotlessApply)
    }
}
