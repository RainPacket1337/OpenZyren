# OpenZyren
Zyren=CCBlueXNaven

## Build

The repository contains the recovered Java sources and resources, including the GUI polygon-clipping overflow fix.

Requirements:

- Java 21
- Gradle 9.0.0 (the wrapper is included)
- A local Minecraft 1.21.10 installation with NeoForge 21.10.64
- JetBrains annotations 26.0.2

Copy local.properties.example to local.properties and set the Minecraft installation path and the annotations JAR path. The Minecraft libraries listed in minecraft-libraries.txt must be present under the installation's libraries directory. Local dependency files are not included in the repository.

Open the project directory in IntelliJ IDEA as a Gradle project and select JDK 21 as the Gradle JVM. On Windows, run:

    .\gradlew.bat build

The output is build/libs/naven-recovered.jar.

The local Gradle build was verified with all 476 source classes represented, 478 generated class files and 40 original resource files. The GUI clipping regression test passed. Game startup and full functional equivalence have not been verified for this project.
