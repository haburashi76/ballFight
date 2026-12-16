package io.github.haburashi76.ballfight.events

import io.github.haburashi76.ballfight.BallLike

class BallHealEvent(
    override val ball: BallLike,
    val healer: BallLike?,
    var amount: Int
): BallEvent, Cancellable {
    override var isCancelled: Boolean = false

    override fun cancel() {
        isCancelled = true
    }
}