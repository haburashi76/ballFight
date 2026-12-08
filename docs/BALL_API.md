# Ball API 사용 가이드

> 이 문서는 현재 `ballFight-core`의 구현을 기준으로 작성되었습니다. 프로젝트가 개발 중이므로 API와 동작은 변경될 수 있습니다.

## 목차

- [1. 확장 프로젝트 만들기](#1-확장-프로젝트-만들기)
- [2. ball.yml과 리소스](#2-ballyml과-리소스)
- [3. 공 클래스 작성](#3-공-클래스-작성)
- [4. 능력 클래스 작성](#4-능력-클래스-작성)
- [5. 이벤트 사용](#5-이벤트-사용)
- [6. 투사체 사용](#6-투사체-사용)
- [7. 무기 능력 사용](#7-무기-능력-사용)
- [8. 이펙트와 사운드](#8-이펙트와-사운드)
- [9. Ball과 Vector 주요 API](#9-ball과-vector-주요-api)
- [10. 빌드 및 설치](#10-빌드-및-설치)
- [주의 사항](#주의-사항)

## 1. 확장 프로젝트 만들기

가장 쉬운 방법은 `ballFight-ball/ball-sample` 프로젝트를 복사해서 새 프로젝트로 사용하는 것입니다.

새 프로젝트 디렉터리 이름은 반드시 `ball-`로 시작해야 합니다.

예시:

```text
ballFight-ball/
├── ball-sample/
└── ball-myball/
    └── src/
        └── main/
            ├── kotlin/
            └── resources/
                ├── ball.yml
                └── icon.png
```

`ballFight-ball/settings.gradle.kts`는 `ball-`로 시작하는 하위 디렉터리를 Gradle 프로젝트로 포함합니다. 상위 프로젝트의 `build.gradle.kts`에서 각 확장 프로젝트에 `ballFight-core`를 `compileOnly`로 연결하므로, 확장 프로젝트에서 코어 API를 사용할 수 있습니다.

새 프로젝트를 만들 때는 샘플 프로젝트의 패키지 구조와 Gradle 설정을 함께 복사한 뒤 프로젝트 이름에 맞게 변경하는 것을 권장합니다.

## 2. ball.yml과 리소스

샘플의 `src/main/resources/ball.yml`은 직접 값을 고정해서 작성하는 파일이 아니라 Gradle이 빌드 중 값을 치환하는 템플릿입니다.

```yaml
group: ${group}
name: ${projectName}
version: ${version}
main: ${group}.ballfight.ball.${packageName}.${ballName.capitalize()}Ball
author: ${author}
```

각 값의 출처는 다음과 같습니다.

| 값 | 출처 및 설명 |
| --- | --- |
| `group` | 루트 `gradle.properties`의 `group` |
| `projectName` | 하위 프로젝트 이름에서 `ball-` 접두사를 제거한 값 |
| `version` | 프로젝트의 Gradle 버전 |
| `packageName` | `projectName`에서 하이픈(`-`)을 제거한 값 |
| `ballName` | `projectName`을 하이픈 기준으로 나눈 뒤 각 단어를 대문자로 시작하도록 합친 값 |
| `author` | 루트 `gradle.properties`의 `author` |

루트 `gradle.properties`에는 다음과 같은 공통 설정이 있습니다.

```properties
group=io.github.haburashi76
version=1.0.0
author=haburashi76
```

따라서 확장 프로젝트마다 `author`를 반복해서 입력할 필요가 없습니다. 필요하다면 루트 Gradle 속성을 변경하면 됩니다.

예를 들어 프로젝트 디렉터리가 `ball-sample`이면 다음 값이 만들어집니다.

- `projectName`: `sample`
- `packageName`: `sample`
- `ballName`: `Sample`
- `main`: `io.github.haburashi76.ballfight.ball.sample.SampleBall`

### 리소스 파일

- `icon.png`: 공 선택 화면 등에 사용되는 공 아이콘입니다. JAR의 루트에 포함해야 합니다.
- 그 외 이미지/미디어: `Ball.getResourceImage(name)`, `Ball.getResourceMedia(name)`로 읽을 수 있습니다. 이 메서드는 JAR 루트에서 이름을 찾으므로 리소스를 넣은 경로와 전달하는 이름을 일치시켜야 합니다.

## 3. 공 클래스 작성

공의 기본 클래스는 `BallConcept`을 상속합니다. 클래스에는 공개된 기본 생성자(no-argument constructor)가 있어야 합니다.

```kotlin
package io.github.haburashi76.ballfight.ball.sample

import io.github.haburashi76.ballfight.BallConcept

class SampleBall : BallConcept() {
    init {
        displayName = "샘플"
        maxHealth = 120
        movementSpeed = 100.0
    }
}
```

주요 속성:

| 속성 | 설명 |
| --- | --- |
| `displayName` | 게임에서 표시할 이름. 하위 클래스의 초기화 코드에서 설정할 수 있습니다. |
| `maxHealth` | 최대 체력. 기본값은 `100`입니다. |
| `movementSpeed` | 기본 이동 속도. 기본값은 `100.0`입니다. |
| `abilities` | 공에 연결된 능력 목록. 런타임이 JAR에서 능력 클래스를 찾아 생성하고 설정합니다. |
| `ball` | 실제 전투에서 사용되는 `Ball` 인스턴스. 런타임이 연결합니다. |
| `icon` | 공 아이콘 이미지. 런타임이 JAR의 `icon.png`를 읽어 설정합니다. |

`abilities`, `ball`, `icon`은 런타임에서 설정되는 값입니다. 일반적인 확장 구현에서는 직접 초기화하지 않아도 됩니다.

## 4. 능력 클래스 작성

능력 클래스는 `Ability`를 상속하는 `PassiveAbility` 또는 `ActiveAbility`로 작성할 수 있습니다. 샘플처럼 클래스 이름을 `Ability`로 시작하게 만드는 것이 중요합니다.

능력 클래스는 다음 패키지 경로 아래에 있어야 합니다.

```text
${group}.ballfight.ball.${name에서 하이픈을 제거한 값}.ability
```

예를 들어 `ball-sample` 프로젝트의 능력 패키지는 다음과 같습니다.

```text
io.github.haburashi76.ballfight.ball.sample.ability
```

로더는 해당 패키지 아래에서 클래스 이름이 `Ability`로 시작하는 클래스 파일을 찾아 능력으로 등록합니다. 내부 클래스(`$`가 포함된 클래스)는 검색 대상에서 제외됩니다. 능력 클래스에는 공개된 기본 생성자가 필요합니다.

### PassiveAbility

항상 적용되는 패시브 능력에 사용합니다.

```kotlin
package io.github.haburashi76.ballfight.ball.sample.ability

import io.github.haburashi76.ballfight.ability.PassiveAbility

class AbilitySample : PassiveAbility() {
    override val name: String = "샘플"

    override fun onEnable() {
        // 전투 준비 시 능력 초기화
    }
}
```

### ActiveAbility

쿨다운을 기준으로 반복 실행되는 능력에 사용합니다.

```kotlin
class AbilityExample : ActiveAbility() {
    override val name: String = "예시"
    override val conceptCooldown: Long = 60L
    override val displayCooldown: Boolean = true

    override fun onReady() {
        // 쿨다운이 끝났을 때 실행할 동작
    }
}
```

- `conceptCooldown`: 재사용 대기 시간. 게임 틱 단위입니다.
- `displayCooldown`: 쿨다운 UI 표시 여부입니다.
- `onReady()`: 쿨다운이 끝나 능력이 다시 준비되었을 때 호출됩니다.

능력에는 런타임이 `ball`과 `ballConcept`을 연결합니다. `ball`은 실제 전투 중인 공이며, `ballConcept`은 해당 공의 설정 객체입니다.

공에 연결된 능력의 `onEnable()`은 전투 준비 과정에서 호출됩니다. 매 틱 갱신이 필요하면 능력 클래스가 `Updatable`을 함께 구현하고 `update()`를 오버라이드할 수 있습니다.

```kotlin
class AbilityUpdater : PassiveAbility(), Updatable {
    override val name = "업데이트 능력"

    override fun update() {
        // 게임 업데이트 루프에서 반복 호출
    }
}
```

## 5. 이벤트 사용

이벤트 핸들러는 능력 클래스의 함수에 `@EventHandler`를 붙여 등록합니다. 핸들러 함수는 이벤트 매개변수를 정확히 하나 받아야 합니다.

```kotlin
class AbilitySample : PassiveAbility() {
    override val name = "샘플"

    @EventHandler(receiver = BallCollideByBallReceiver::class)
    fun onCollide(event: BallCollideByBallEvent) {
        event.with.damage(5, ball)
    }
}
```

`receiver`는 이벤트를 어느 공의 능력에 전달할지 결정하는 클래스입니다.

```kotlin
class BallCollideByBallReceiver : EventReceiver<BallCollideByBallEvent> {
    override fun getReceiver(event: BallCollideByBallEvent): Ball {
        return event.ball
    }
}
```

위 예제는 이벤트의 `ball`에 연결된 능력에 이벤트를 전달합니다. `event.with`는 충돌한 상대 공이므로, 예제에서는 상대에게 피해를 줍니다.

리시버 클래스도 런타임에서 리플렉션으로 기본 생성자를 호출하므로 공개된 기본 생성자가 있어야 합니다.

### 기본 제공 이벤트

| 이벤트 | 주요 데이터 |
| --- | --- |
| `BallCollideEvent` | 충돌한 공 `ball`, 충돌 전/후 방향 `oldDirection`, `newDirection` |
| `BallCollideByBallEvent` | 위 데이터와 상대 공 `with` |
| `BallDamageEvent` | 대상 공 `ball`, 공격자 `damager`, 피해량 `amount` |
| `BallHealEvent` | 대상 공 `ball`, 회복자 `healer`, 회복량 `amount` |
| `MatchStartEvent` | 시작한 경기 `match` |

피해 이벤트를 대상 공 기준으로 받으려면 기본 리시버를 사용할 수 있습니다.

```kotlin
@EventHandler(receiver = EventReceiver.BallDamage.Victim::class)
fun onDamaged(event: BallDamageEvent) {
    // 내 공이 피해를 받았을 때
}
```

공격자 기준으로 받으려면 `EventReceiver.BallDamage.Damager`를 사용합니다.

```kotlin
@EventHandler(receiver = EventReceiver.BallDamage.Damager::class)
fun onAttack(event: BallDamageEvent) {
    // 내 공이 공격했을 때
}
```

`BallDamageEvent`와 `BallHealEvent`는 취소할 수 있는 이벤트입니다. 이벤트 핸들러에서 `event.cancel()`을 호출하면 해당 피해/회복 처리가 취소됩니다. 두 이벤트의 `amount`도 변경할 수 있습니다.

## 6. 투사체 사용

능력에서 `launchProjectile()`을 호출해 투사체를 발사할 수 있습니다. 투사체는 `Projectile`을 상속하고 이동 속도 벡터를 설정해야 합니다.

```kotlin
import io.github.haburashi76.ballfight.ability.Projectile
import io.github.haburashi76.ballfight.utils.Vector
import javafx.scene.paint.Color
import javafx.scene.paint.Paint

class SampleProjectile : Projectile(500.0) {
    override val fill: Paint = Color.ORANGE
    override val strokeWidth: Double = 1.0

    init {
        velocity = Vector(0.0, -300.0)
    }

    override fun onHit(result: HitResult) {
        result.hitBalls.damage(10, shooter)
        remove()
    }
}
```

능력에서 발사합니다.

```kotlin
launchProjectile(
    SampleProjectile(),
    ball.location!!.clone()
)
```

- 생성자의 `range`는 투사체의 최대 이동 거리입니다.
- `velocity`는 이동 방향과 속도를 나타내는 벡터입니다.
- `fill`, `strokeWidth`는 화면에 표시되는 투사체 원의 모양을 설정합니다.
- `hitRange`는 투사체의 충돌 반경이며 기본값은 `10.0`입니다.
- `onLaunched()`, `onMove(movement)`, `onHit(result)`, `onRemove()`를 필요에 따라 오버라이드할 수 있습니다.
- `hittable()`을 오버라이드하면 기본 대상인 상대 공 대신 다른 대상을 지정할 수 있습니다.
- `remove()`를 호출하면 투사체가 제거됩니다.

투사체 이동과 충돌 검사는 게임 업데이트 루프에서 처리됩니다. `onMove`의 `Movement`에는 이동 전 위치 `from`과 이동 후 위치 `to`가 들어 있습니다.

## 7. 무기 능력 사용

무기처럼 회전하며 상대 공과 충돌하는 기능은 `WeaponAbility`를 구현해 만들 수 있습니다.

```kotlin
class AbilityWeapon : PassiveAbility(), WeaponAbility {
    override val name: String = "무기"
    override var weapon: Weapon? = null

    override fun onEnable() {
        weapon = Weapon(
            ball,
            this,
            ImagePattern(ball.getResourceImage("sword.png")),
            400.0,
            30.0
        )
    }

    override fun onWeaponHit(hit: Ball) {
        hit.damage(5, ball)
        playEffect(Effect.SHAKE, ball.location!!)
    }
}
```

`Weapon` 생성자 인자는 순서대로 공, 능력, Paint, 높이, 너비, 초기 회전각(기본값 `0.0`), 회전 속도(기본값 `240.0`)입니다.

`Weapon`은 생성 시 `ball.location`을 사용하므로 전투 준비 후 호출되는 `onEnable()`에서 생성하는 것이 안전합니다. 무기 능력은 `weapon`을 반드시 설정해야 합니다. 현재 전투 업데이트는 `WeaponAbility`의 `weapon`을 non-null로 사용합니다.

## 8. 이펙트와 사운드

능력 또는 공에서 이펙트를 재생할 수 있습니다.

```kotlin
playEffect(Effect.EXPLOSION, ball.location!!)
playEffect(Effect.SHAKE, ball.location!!)
playEffect(Effect.text("Hit!", Color.YELLOW), ball.location!!)
```

현재 제공되는 이펙트에는 `Effect.EXPLOSION`, `Effect.BIG_EXPLOSION`, `Effect.SHAKE`, `Effect.text(text, color)`가 있습니다.

사운드는 JAR 리소스에서 Media를 가져온 다음 재생할 수 있습니다.

```kotlin
val media = ball.getResourceMedia("hit.mp3")
playSound(media, 0.8)
```

사운드 파일도 JAR 안의 경로와 전달하는 이름을 일치시켜야 합니다.

## 9. Ball과 Vector 주요 API

### Ball

능력에서 자주 사용하는 `Ball` API입니다.

| API | 설명 |
| --- | --- |
| `ball.health` | 현재 체력 |
| `ball.concept` | 공의 설정 객체 |
| `ball.location` | 현재 위치(`Vector?`) |
| `ball.velocity` | 현재 속도(`Vector?`) |
| `ball.opposite` | 상대 공(`Ball?`) |
| `ball.isAlive` | 생존 여부 |
| `ball.damage(amount, damager)` | 피해 적용 및 피해 이벤트 호출 |
| `ball.heal(amount, healer)` | 회복 적용 및 회복 이벤트 호출 |
| `ball.knockBack(velocity, time)` | 일정 시간 넉백 속도 적용 |
| `ball.disappear(ticks)` | 지정한 틱 동안 사라짐 상태 설정 |
| `ball.playEffect(effect, location)` | 이펙트 재생 |
| `ball.runTask(delay, runnable)` | 지연 실행 작업 등록 |
| `ball.runTaskTimer(delay, period, runnable)` | 반복 작업 등록 |
| `ball.stopTask(id)` | 반복 작업 취소 |
| `ball.getResourceImage(name)` | JAR에서 이미지 읽기 |
| `ball.getResourceMedia(name)` | JAR에서 미디어 읽기 |

`location`과 `velocity`는 nullable입니다. 사용하기 전에 값이 설정되어 있는지 확인해야 합니다. `opposite` 역시 경기가 연결된 뒤에만 존재합니다.

### Vector

`Vector`는 2차원 벡터입니다.

```kotlin
val direction = Vector(1.0, 0.0)
val velocity = direction * 200.0
val next = ball.location!! + velocity / 60.0
```

- `Vector(x, y)`: x/y 성분으로 생성합니다.
- `Vector(angle)`: 라디안 각도로 단위 벡터를 생성합니다.
- `length`: 벡터 길이
- `normalize()`: 단위 벡터로 정규화
- `setLength(value)`: 길이 변경
- `add()`, `multiply()`, `divide()`, `rotate()`: 현재 벡터를 변경하는 메서드
- `+`, `-`, `*`, `/`: 원본을 복제한 새 벡터를 반환하는 연산자
- `distance(other)`: 다른 벡터까지의 거리
- `dot(other)`: 내적
- `angle(other)`: 두 벡터 사이의 각도(라디안)

## 10. 빌드 및 설치

루트 디렉터리에서 전체 빌드를 실행할 수 있습니다.

```bash
./gradlew build
```

특정 공 확장 프로젝트는 프로젝트 이름에서 `ball-`을 뺀 이름의 루트 태스크로 JAR를 빌드할 수 있습니다. 예를 들어 `ball-sample`은 다음과 같습니다.

```bash
./gradlew sample
```

생성된 확장 JAR을 애플리케이션 실행 위치의 `balls/` 디렉터리에 넣고 애플리케이션을 실행하면 로드됩니다. JAR의 루트에는 `ball.yml`과 `icon.png`가 포함되어야 합니다.

## 주의 사항

- 확장 공 클래스와 능력 클래스, 이벤트 리시버 클래스는 리플렉션으로 생성되므로 공개된 기본 생성자가 필요합니다.
- 능력 클래스 파일 이름은 `Ability`로 시작해야 하며, 지정된 `.ability` 패키지 아래에 있어야 합니다.
- 이벤트 핸들러 함수는 이벤트 매개변수를 하나만 받아야 합니다.
- `ball.location`, `ball.velocity`, `ball.opposite` 등 nullable 값에 주의하세요.
- JavaFX 객체를 다루는 기능은 게임의 JavaFX 업데이트 흐름과 연관됩니다. 별도 스레드에서 UI를 직접 변경하지 마세요.
- 이 문서는 현재 저장소의 구현을 설명합니다. API가 변경되면 샘플 코드와 함께 갱신해야 합니다.
