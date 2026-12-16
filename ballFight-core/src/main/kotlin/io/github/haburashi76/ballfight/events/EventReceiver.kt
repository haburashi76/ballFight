package io.github.haburashi76.ballfight.events

import io.github.haburashi76.ballfight.BallLike

interface EventReceiver<T: Event> {
    fun getReceiver(event: T): BallLike?
    class BallDamage {
        class Damager: EventReceiver<BallDamageEvent> {
            override fun getReceiver(event: BallDamageEvent): BallLike? {
                return event.damager
            }
        }
        class Victim: EventReceiver<BallDamageEvent> {
            override fun getReceiver(event: BallDamageEvent): BallLike {
                return event.ball
            }
        }
    }
}