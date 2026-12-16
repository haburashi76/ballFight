package io.github.haburashi76.ballfight.ability

import io.github.haburashi76.ballfight.BallLike
import javafx.scene.paint.ImagePattern
import javafx.scene.paint.Paint
import javafx.scene.shape.Rectangle
import javafx.scene.shape.Shape
import javafx.scene.transform.Rotate

interface WeaponAbility {
    var weapon: Weapon?
    fun onWeaponHit(hit: BallLike)
}
class Weapon(
    val ball: BallLike,
    val ability: WeaponAbility,
    val paint: Paint,
    height: Double,
    width: Double,
    initialRotate: Double = 0.0,
    var speed: Double = 240.0
) {
    var hit: MutableSet<BallLike> = mutableSetOf()

    var height = height
        set(value) {
            field = value
            rectangle.height = field
            if (paint is ImagePattern) {
                rectangle.fill = ImagePattern(
                    paint.image
                )
            }
        }

    var width = width
        set(value) {
            field = value
            rectangle.width = field
            if (paint is ImagePattern) {
                rectangle.fill = ImagePattern(
                    paint.image)
            }
        }

    val rectangle = Rectangle(width, height, paint)

    val rotate = Rotate(initialRotate, ball.location!!.x, ball.location!!.y)

    init {
        rectangle.transforms.add(rotate)
        rectangle.x = ball.location!!.x - width * 0.5
        rectangle.y = ball.location!!.y - height
    }

    fun update() {
        rectangle.x = ball.location!!.x - width * 0.5
        rectangle.y = ball.location!!.y - height

        rotate.pivotX = ball.location!!.x
        rotate.pivotY = ball.location!!.y

        rotate.angle += speed / 60

        val check = checkHit()

        check.forEach {
            if (it !in hit) {
                hit += it
                if (it.buffMap["disappear"] == null && ball.buffMap["disappear"] == null) {
                    ability.onWeaponHit(it)
                }
            }
        }
        val iterator = hit.iterator()
        while (iterator.hasNext()) {
            if (iterator.next() !in check) {
                iterator.remove()
            }
        }
    }

    private fun checkHit(): List<BallLike> {
        val match = ball.match ?: return emptyList()
        val result = ArrayList<BallLike>()

        for (enemy in ball.enemy) {
            val enemyView = match.ballViews[enemy] ?: continue
            val bounds = Shape.intersect(rectangle, enemyView).boundsInLocal
            if (bounds.width > 0.0 && bounds.height > 0.0) {
                result.add(enemy)
            }
        }

        return result
    }
}