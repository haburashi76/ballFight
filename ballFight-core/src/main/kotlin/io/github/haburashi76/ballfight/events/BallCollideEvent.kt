package io.github.haburashi76.ballfight.events

import io.github.haburashi76.ballfight.BallLike
import io.github.haburashi76.ballfight.utils.Vector

open class BallCollideEvent(
    override val ball: BallLike,
    open val oldDirection: Vector,
    open val newDirection: Vector
): BallEvent