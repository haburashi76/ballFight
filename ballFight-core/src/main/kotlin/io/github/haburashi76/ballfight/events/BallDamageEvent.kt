package io.github.haburashi76.ballfight.events

import io.github.haburashi76.ballfight.BallLike

class BallDamageEvent(
    override val ball: BallLike,
    val damager: BallLike?,
    var amount: Int
): BallEvent, Cancellable {
    override var isCancelled: Boolean = false

    override fun cancel() {
        isCancelled = true
    }
}