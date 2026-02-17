plugins {
    java
    application
    id ("org.openjfx.javafxplugin") version ("0.1.0")
}

repositories {
    flatDir {
        name = "libs dir"
        dir(files("../lib"))
    }
    mavenCentral()
}

dependencies {
    implementation (files("../lib/core-3.4.0.jar"))
    implementation (files("../lib/gson-2.8.5.jar"))
    implementation (files("../lib/javase-3.4.0.jar"))
    implementation (files("../lib/log4j-1.2.17.jar"))
    implementation (files("../lib/log4j-1.2.17-javadoc.jar"))
    implementation (files("../lib/mysql-connector-java-8.0.17.jar"))
}

javafx {
    version = "17.0.8"
    modules = listOf("javafx.controls", "javafx.fxml", "javafx.swing")
}

application {
    mainClass = "proyecto.Main"
}

