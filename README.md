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

---

# 한국어

BallFight는 JavaFX를 기반으로 제작된 Kotlin/JVM 게임 프로젝트입니다. 사용자가 커스터마이징할 수 있는 공들의 대전을 중심으로 설계되었으며, 외부 JAR 파일을 통해 새로운 공과 능력을 추가할 수 있는 확장 가능한 구조를 지향합니다.

> **프로젝트 상태:** 현재 개발 중입니다. API와 프로젝트 구조는 변경될 수 있습니다.

## 주요 기능

- **공 기반 대전** — 체력, 이동 속도 등의 속성을 설정할 수 있는 공을 사용합니다.
- **능력 시스템** — 게임의 이벤트 시스템을 통해 능력이 전투 로직에 개입할 수 있습니다.
- **이벤트 기반 구조** — 게임 중 발생하는 이벤트를 확장 지점으로 활용할 수 있습니다.
- **외부 확장 기능** — 공 구현을 JAR 파일로 패키징하여 실행 중에 불러올 수 있습니다.
- **JavaFX 인터페이스** — JavaFX를 사용하여 데스크톱 UI를 제공합니다.

## 프로젝트 구조

이 프로젝트는 Gradle 멀티 프로젝트 빌드로 구성되어 있습니다.

| 모듈 | 설명 |
| --- | --- |
| `ballFight-core` | 메인 애플리케이션 및 게임 핵심 API/런타임 |
| `ballFight-ball` | 외부 공 구현을 위한 상위 프로젝트 |

`ballFight-ball` 프로젝트 아래에는 개별 `ball-*` 하위 프로젝트를 배치할 수 있습니다. 해당 디렉터리가 존재하면 Gradle 설정에서 하위 프로젝트로 인식합니다.

## 개발 환경

- **JDK 17**
- Gradle Wrapper (저장소에 Gradle Wrapper 설정이 포함되어 있습니다.)
- JavaFX 17 (Gradle을 통해 의존성이 설정됩니다.)

현재 프로젝트는 Kotlin 1.8.22와 Gradle 8.7을 사용합니다.

## 빌드 및 실행

저장소를 복제합니다.

```bash
git clone https://github.com/haburashi76/ballFight.git
cd ballFight
```

전체 프로젝트를 빌드합니다.

**Linux / macOS**
```bash
./gradlew build
```

**Windows**
```bat
gradlew.bat build
```

핵심 애플리케이션을 실행합니다.

**Linux / macOS**
```bash
./gradlew :ballFight-core:run
```

**Windows**
```bat
gradlew.bat :ballFight-core:run
```

## 공 확장 기능 추가하기

공 확장 기능은 실행 중 JAR 파일 형태로 불러옵니다.

1. `ballFight-ball/` 아래에 `ball-`로 시작하는 디렉터리 이름으로 확장 프로젝트를 만듭니다. (예: `ball-example`)
2. 확장 기능의 Kotlin 구현과 리소스를 추가합니다.
3. 빌드 결과 JAR에 `ball.yml` 파일을 포함합니다.
4. 확장 JAR을 빌드한 뒤 애플리케이션의 `balls/` 디렉터리에 넣습니다.

`ball.yml` 파일에는 다음 항목을 작성합니다.

```yaml
group: example
name: example-ball
version: 1.0.0
main: example.ball.ExampleBall
author: YourName
```

| 항목 | 필수 여부 | 설명 |
| --- | --- | --- |
| `group` | 필수 | 확장 기능의 그룹 또는 네임스페이스 |
| `name` | 필수 | 확장 기능의 이름 |
| `version` | 필수 | 확장 기능의 버전 |
| `main` | 필수 | 진입점으로 사용할 메인 클래스 |
| `author` | 선택 | 확장 기능 제작자 |

확장 기능의 식별자는 `group`과 `name`을 조합하여 만들어집니다.

확장 API는 아직 변경될 수 있습니다. 확장 기능을 구현하기 전에 `ballFight-core`의 소스 코드를 확인해 주세요.

## 런타임 파일

애플리케이션은 실행 파일이 위치한 곳의 `balls/` 디렉터리에서 확장 JAR 파일을 찾습니다. 확장 기능 업데이트 파일을 처리하기 위해 `balls/update/` 디렉터리도 사용합니다.

## 사용 기술

- Kotlin
- Java 17
- JavaFX 17
- Gradle Kotlin DSL

## 기여하기

이슈와 Pull Request를 환영합니다. 프로젝트가 활발히 개발 중이므로 확장 기능을 제작하거나 내부 구현에 의존하기 전에 최신 소스 코드와 API를 확인해 주세요.

## 라이선스

현재 저장소에는 라이선스가 지정되어 있지 않습니다. 라이선스가 추가되기 전까지는 소스 코드를 제한 없이 재사용하거나 재배포할 수 있다고 간주해서는 안 됩니다.
