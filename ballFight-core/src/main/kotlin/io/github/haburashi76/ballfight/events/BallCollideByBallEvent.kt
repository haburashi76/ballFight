package io.github.haburashi76.ballfight.events

import io.github.haburashi76.ballfight.BallLike
import io.github.haburashi76.ballfight.utils.Vector

class BallCollideByBallEvent(
    override val ball: BallLike,
    val with: BallLike,
    override val oldDirection: Vector,
    override val newDirection: Vector
): BallCollideEvent(
    ball,
    oldDirection,
    newDirection
)