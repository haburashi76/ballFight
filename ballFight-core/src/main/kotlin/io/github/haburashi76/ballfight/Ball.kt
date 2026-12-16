package io.github.haburashi76.ballfight

import io.github.haburashi76.ballfight.utils.Vector
import java.io.File
import java.util.UUID

open class Ball: BallLike {
    override lateinit var file: File

    override val tasks: MutableList<UUID> = mutableListOf()

    override var match: MatchLike? = null

    override val enemy: List<BallLike>
        get() = (match as Match).let { it.balls.toList().filter { ball -> ball != this } }

    override lateinit var concept: BallConcept

    override var health: Int = 0

    override var location: Vector? = null

    override var velocity: Vector? = null

    override val buffMap: MutableMap<String, Long> = mutableMapOf()
}