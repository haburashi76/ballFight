# BallFight

BallFight is a Kotlin/JVM game project built with JavaFX. It focuses on battles between customizable balls and supports external ball extensions packaged as JAR files.

> **Project status:** Under development. APIs and project structure may change.

## Features

- **Ball-based battles** — balls have configurable health, movement speed, and abilities.
- **Ability system** — passive and active abilities can react to gameplay events.
- **Event-driven architecture** — extensions can handle collision, damage, healing, and match events.
- **External extensions** — ball implementations are loaded from JAR files at runtime.
- **JavaFX interface** — desktop UI built with JavaFX.

## Project structure

This is a Gradle multi-project build.

| Module | Description |
| --- | --- |
| `ballFight-core` | Main application and core game API/runtime |
| `ballFight-ball` | Parent project for ball extensions |
| `ballFight-ball/ball-sample` | Sample ball extension |
| `ballFight-ball/ball-weapon` | Weapon-based sample extension |

Directories under `ballFight-ball/` whose names start with `ball-` are included as extension subprojects.

## Requirements

- JDK 17
- Gradle Wrapper (included)
- JavaFX 17 (configured through Gradle)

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

## Creating a ball extension

The recommended starting point is to copy `ballFight-ball/ball-sample` and rename the copied project directory so it starts with `ball-` (for example, `ball-myball`).

The shared Gradle configuration provides the core dependency and expands the `ball.yml` template during resource processing. The sample descriptor is:

```yaml
group: ${group}
name: ${projectName}
version: ${version}
main: ${group}.ballfight.ball.${packageName}.${ballName.capitalize()}Ball
author: ${author}
```

These placeholders are supplied by Gradle:

- `group`, `version`, and `author` come from the root `gradle.properties`.
- `projectName` is the subproject directory name without the `ball-` prefix.
- `packageName` is `projectName` with hyphens removed.
- `ballName` is the project name split on hyphens and joined in capitalized form.

For example, the `ball-sample` project generates the main class path `io.github.haburashi76.ballfight.ball.sample.SampleBall` when using the repository's default `group`.

The root `gradle.properties` currently contains:

```properties
group=io.github.haburashi76
version=1.0.0
author=haburashi76
```

You normally do not need to hard-code these values in each extension's YAML file. Keep the package and class names consistent with the generated `main` path. The JAR must contain `ball.yml` and an `icon.png` at its root.

### Build an extension

For example, build the `ball-sample` extension with:

```bash
./gradlew sample
```

Place the resulting extension JAR in the application's `balls/` directory.

### Ball API guide

See **[Ball API 사용 가이드](docs/BALL_API.md)** for the extension project layout, `BallConcept`, passive/active abilities, event handlers, projectiles, weapons, effects, resources, and common `Ball`/`Vector` APIs.

## Runtime files

The application looks for extension JARs in a `balls/` directory next to the application. It also uses `balls/update/` for extension update files.

## Tech stack

- Kotlin 1.8.22
- Java 17
- JavaFX 17
- Gradle Kotlin DSL / Gradle 8.7

## Contributing

Issues and pull requests are welcome. Since the project is under active development, check the current source and API before building extensions or depending on internal implementation details.

## License

No license has been specified in this repository yet. Until a license is added, the source code should not be assumed to be available for unrestricted reuse or redistribution.

---

# 한국어

BallFight는 JavaFX 기반의 Kotlin/JVM 게임 프로젝트입니다. 커스터마이징 가능한 공들의 대전을 중심으로 하며, JAR 파일 형태의 외부 공 확장 기능을 지원합니다.

> **프로젝트 상태:** 현재 개발 중입니다. API와 프로젝트 구조는 변경될 수 있습니다.

## 주요 기능

- **공 기반 대전** — 체력, 이동 속도, 능력을 설정할 수 있는 공을 사용합니다.
- **능력 시스템** — 패시브 및 액티브 능력이 게임 이벤트에 반응할 수 있습니다.
- **이벤트 기반 구조** — 충돌, 피해, 회복, 경기 시작 이벤트를 확장 지점으로 사용할 수 있습니다.
- **외부 확장 기능** — 공 구현을 JAR 파일로 패키징하여 실행 시 불러옵니다.
- **JavaFX 인터페이스** — JavaFX 기반 데스크톱 UI를 제공합니다.

## 프로젝트 구조

이 프로젝트는 Gradle 멀티 프로젝트 빌드로 구성되어 있습니다.

| 모듈 | 설명 |
| --- | --- |
| `ballFight-core` | 메인 애플리케이션 및 게임 핵심 API/런타임 |
| `ballFight-ball` | 공 확장 프로젝트의 상위 프로젝트 |
| `ballFight-ball/ball-sample` | 샘플 공 확장 프로젝트 |
| `ballFight-ball/ball-weapon` | 무기 능력 샘플 프로젝트 |

`ballFight-ball/` 아래에서 이름이 `ball-`로 시작하는 디렉터리는 확장 프로젝트로 자동 포함됩니다.

## 개발 환경

- JDK 17
- Gradle Wrapper (저장소에 포함)
- JavaFX 17 (Gradle에서 설정)

현재 Kotlin 1.8.22와 Gradle 8.7을 사용합니다.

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

## 공 확장 기능 만들기

가장 쉬운 방법은 `ballFight-ball/ball-sample`을 복사한 뒤 새 디렉터리 이름을 `ball-`로 시작하도록 바꾸는 것입니다. (예: `ball-myball`)

공통 Gradle 설정이 코어 의존성을 제공하고, 리소스 처리 과정에서 `ball.yml` 템플릿의 값을 자동으로 치환합니다. 샘플의 `ball.yml`은 다음과 같습니다.

```yaml
group: ${group}
name: ${projectName}
version: ${version}
main: ${group}.ballfight.ball.${packageName}.${ballName.capitalize()}Ball
author: ${author}
```

각 값은 Gradle에서 가져옵니다.

- `group`, `version`, `author`: 루트 `gradle.properties`에 정의된 값
- `projectName`: 하위 프로젝트 디렉터리 이름에서 `ball-`을 제거한 값
- `packageName`: `projectName`에서 하이픈(`-`)을 제거한 값
- `ballName`: 프로젝트 이름을 하이픈 기준으로 나눈 뒤 각 단어를 대문자로 시작하도록 합친 값

예를 들어 `ball-sample`은 기본 `group` 설정에서 `io.github.haburashi76.ballfight.ball.sample.SampleBall`을 메인 클래스로 사용합니다.

루트 `gradle.properties`의 현재 값은 다음과 같습니다.

```properties
group=io.github.haburashi76
version=1.0.0
author=haburashi76
```

일반적으로 각 확장 프로젝트의 YAML에 이 값을 직접 입력할 필요가 없습니다. 생성되는 `main` 경로와 Kotlin 패키지 및 클래스 이름을 일치시켜야 합니다. 빌드된 JAR의 루트에는 `ball.yml`과 `icon.png`가 포함되어야 합니다.

### 공 확장 프로젝트 빌드

예를 들어 `ball-sample` 프로젝트는 다음 명령으로 빌드할 수 있습니다.

```bash
./gradlew sample
```

생성된 확장 JAR을 애플리케이션 실행 위치의 `balls/` 디렉터리에 넣으면 됩니다.

### 공 API 사용 가이드

확장 프로젝트 구조, `BallConcept`, 패시브/액티브 능력, 이벤트 핸들러, 투사체, 무기, 이펙트, 리소스 및 `Ball`/`Vector` API는 **[공 API 사용 가이드](docs/BALL_API.md)**를 참고해 주세요.

## 런타임 파일

애플리케이션은 실행 파일이 위치한 곳의 `balls/` 디렉터리에서 확장 JAR을 찾습니다. 업데이트 파일은 `balls/update/` 디렉터리를 사용합니다.

## 사용 기술

- Kotlin 1.8.22
- Java 17
- JavaFX 17
- Gradle Kotlin DSL / Gradle 8.7

## 기여하기

이슈와 Pull Request를 환영합니다. 프로젝트가 개발 중이므로 확장 기능을 제작하거나 내부 구현에 의존하기 전에 최신 소스 코드와 API를 확인해 주세요.

## 라이선스

현재 저장소에는 라이선스가 지정되어 있지 않습니다. 라이선스가 추가되기 전까지는 소스 코드를 제한 없이 재사용하거나 재배포할 수 있다고 간주해서는 안 됩니다.
