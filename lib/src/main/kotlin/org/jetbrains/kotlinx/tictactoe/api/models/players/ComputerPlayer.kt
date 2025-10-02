package org.jetbrains.kotlinx.tictactoe.api.models.players

import org.jetbrains.kotlinx.tictactoe.api.models.strategy.AutomatedMoveStrategy
import java.util.*

data class ComputerPlayer(
    override val id: String = UUID.randomUUID().toString(),
    override val name: String,
    override val mark: String = "", // default empty for automatic assignment
    val moveStrategy: AutomatedMoveStrategy
) : Player {
    override fun copy(mark: String): Player {
        return ComputerPlayer(this.id, this.name, mark, moveStrategy)
    }
}
