package io.github.haburashi76.ballfight.events

import io.github.haburashi76.ballfight.BallLike

interface BallEvent: Event {
    val ball: BallLike
}