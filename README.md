# BallFight

BallFight is a Kotlin/JVM game project built with JavaFX. It is designed around battles between customizable balls, with an extensible structure that allows additional ball types and abilities to be loaded from external JAR files.

> **Project status:** Under development. APIs and project structure may change.

## Features

- **Ball-based battles** — battle entities have configurable properties such as health and movement speed.
- **Ability system** — abilities can interact with the battle through the game's event system.
- **Event-driven architecture** — game events provide extension points for reacting to gameplay.
- **External extensions** — ball implementations can be packaged as JAR files and loaded at runtime.
- **JavaFX interface** — the application uses JavaFX for its desktop UI.

## Project structure

This is a Gradle multi-project build.

| Module | Description |
| --- | --- |
| `ballFight-core` | Main application and core game API/runtime |
| `ballFight-ball` | Parent project for external ball implementations |

The `ballFight-ball` project can contain individual `ball-*` subprojects. These are discovered by the Gradle settings when their directories are present.

## Requirements

- **JDK 17**
- Gradle Wrapper (the repository includes Gradle Wrapper configuration)
- JavaFX 17 dependencies are configured through Gradle

The project currently uses Kotlin 1.8.22 and Gradle 8.7.

## Build and run

Clone the repository:

```bash
git clone https://github.com/haburashi76/ballFight.git
cd ballFight
```

Build all projects:

**Linux / macOS**
```bash
./gradlew build
```

**Windows**
```bat
gradlew.bat build
```

Run the core application:

**Linux / macOS**
```bash
./gradlew :ballFight-core:run
```

**Windows**
```bat
gradlew.bat :ballFight-core:run
```

## Adding a ball extension

Ball extensions are loaded from JAR files at runtime.

1. Create an extension project under `ballFight-ball/` using a directory name beginning with `ball-` (for example, `ball-example`).
2. Add the extension's Kotlin implementation and resources.
3. Include a `ball.yml` file in the resulting JAR.
4. Build the extension JAR and place it in the application's `balls/` directory.

A `ball.yml` descriptor contains the following required fields:

```yaml
group: example
name: example-ball
version: 1.0.0
main: example.ball.ExampleBall
author: YourName
```

| Field | Required | Description |
| --- | --- | --- |
| `group` | Yes | Extension group / namespace |
| `name` | Yes | Extension name |
| `version` | Yes | Extension version |
| `main` | Yes | Main class entry point |
| `author` | No | Extension author |

The extension identifier is formed from `group` and `name`.

The exact extension API is still evolving. Check the source code in `ballFight-core` before implementing an extension.

## Runtime files

The application looks for extension JARs in a `balls/` directory next to the application. It also uses a `balls/update/` directory for extension update files.

## Tech stack

- Kotlin
- Java 17
- JavaFX 17
- Gradle Kotlin DSL

## Contributing

Issues and pull requests are welcome. Since the project is under active development, please check the current source and API before building extensions or depending on internal implementation details.

## License

No license has been specified in this repository yet. Until a license is added, the source code should not be assumed to be available for unrestricted reuse or redistribution.
