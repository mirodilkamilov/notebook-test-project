package org.jetbrains.kotlinx.tictactoe.api.models.players

import org.jetbrains.kotlinx.tictactoe.api.board.Mark
import org.jetbrains.kotlinx.tictactoe.api.models.strategy.AutomatedMoveStrategy

data class ComputerPlayer(
    override val name: String,
    override val mark: Mark,
    val moveStrategy: AutomatedMoveStrategy
) : Player {
    override fun copy(mark: Mark): Player {
        return ComputerPlayer(this.name, mark, moveStrategy)
    }
}
