package io.github.haburashi76.ballfight.ability

import io.github.haburashi76.ballfight.BallLike
import io.github.haburashi76.ballfight.Match
import io.github.haburashi76.ballfight.utils.Vector
import io.github.haburashi76.ballfight.utils.div
import io.github.haburashi76.ballfight.utils.times
import io.github.haburashi76.ballfight.view.BattleScene
import io.github.haburashi76.ballfight.view.BossBattleScene
import javafx.scene.paint.Paint

abstract class Projectile(val range: Double) {
    abstract val fill: Paint?

    abstract val strokeWidth: Double

    lateinit var shooter: BallLike

    var hitRange = 10.0

    var isValid = true

    var velocity: Vector = Vector(0.0, 0.0)

    var launched: Boolean = false
        internal set

    var movedDistance = 0.0
        private set

    var location = Vector(0.0, 0.0)
        private set

    val shape
        get() = if (shooter.match is Match) BattleScene.projectileShapes[this] else BossBattleScene.projectileShapes[this]

    internal fun init(location: Vector) {
        this.location = location
    }

    open fun hittable(): List<BallLike> {
        return shooter.enemy.filter { it.isAlive }
    }

    internal fun update() {
        if (!isValid) {
            remove()
            return
        }

        val currentFPS = if (shooter.match is Match) BattleScene.currentFPS else BossBattleScene.currentFPS

        if (velocity.length == 0.0) {
            remove()
            return
        }

        val currentLocation = location.clone()
        val targetLocation = location.clone()

        val remainRange = range - movedDistance

        val velocity = velocity.clone()
        var speed = velocity.length

        if (movedDistance >= range) {
            remove()
            return
        } else if (remainRange < speed * 2 / currentFPS) {
            speed = remainRange
            velocity.setLength(speed * currentFPS / 2)
        }

        targetLocation.add(velocity * 2.005 / currentFPS)

        val movement = Movement(currentLocation, targetLocation)

        onMove(movement)

        location = movement.to

        movedDistance += movement.from.distance(movement.to)

        val hit = hitCheck()

        if (hit.isNotEmpty()) {
            hit.forEach {
                onHit(it)
            }
        }
    }

    private fun hitCheck(): List<HitResult> {
        val hittable = hittable()

        val hit = mutableListOf<HitResult>()

        hittable.forEach {
            val distance = it.location?.distance(location) ?: return@forEach
            if (distance <= it.radius + hitRange && it.buffMap["disappear"] == null) {
                hit.add(HitResult(it))
            }
        }
        return hit
    }

    protected open fun onMove(movement: Movement) {}

    protected open fun onHit(result: HitResult) {}

    protected open fun onRemove() {}

    open fun onLaunched() {}

    fun remove() {
        if (!isValid) return
        isValid = false
        onRemove()
    }

    class Movement(val from: Vector, val to: Vector)

    class HitResult(val hitBalls: BallLike)
}