plugins {
    java
    application
}

repositories {
    flatDir {
        name = "libs dir"
        dir(files("lib"))
    }
    mavenCentral()
}

dependencies {
    implementation (files("lib/core-3.4.0.jar"))
    implementation (files("lib/gson-2.8.5.jar"))
    implementation (files("lib/javase-3.4.0.jar"))
    implementation (files("lib/log4j-1.2.17.jar"))
    implementation (files("lib/log4j-1.2.17-javadoc.jar"))
    implementation (files("lib/mysql-connector-java-8.0.17.jar"))
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(8))
    }
}

sourceSets {
    main {
        java {
            setSrcDirs(listOf("src"))
        }
    }
}


application {
    mainClass = "proyecto.Main"
}

ant.importBuild("build.xml") { oldTargetName ->
    when (oldTargetName) {
        "build" -> "ant_build"
        "prepare" -> oldTargetName
        else -> "ant_$oldTargetName"
    }
}


