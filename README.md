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
## Semantic mapping

The mappings directory includes the original archive names and descriptors, the previous recovery names, the current class/member names, and compiled signature checks. Original debug names stripped before compilation cannot be recovered exactly. Class names and member names marked inferred_rename are evidence-based proposed names rather than original source identifiers. Markers with generic names and type-derived local names are provisional. Members marked unresolved_original_name retain their original short identifiers pending further semantic analysis.

Use the semanticSmoke Gradle task to run the polygon regression, event bus test, MessagePack roundtrip and non-initializing class linkage/annotation checks in addition to the normal build. This does not launch Minecraft.

## Runtime startup verification

The reconstructed JAR was loaded in an isolated Minecraft 1.21.10 / NeoForge 21.10.64 client profile with an empty local configuration directory, Java 21 and offline test credentials. NeoForge discovered the mod, built the transformed game classloader, initialized Mixin and the Naven client, created the bundled default configurations, and completed audio and texture atlas initialization. The process was stopped after startup. No multiplayer connection or singleplayer gameplay was tested. Network-dependent Realms/authlib operations reported expected connection errors in the isolated environment.
