package org.jetbrains.kotlinx.tictactoe.api.models.players

import org.jetbrains.kotlinx.tictactoe.api.board.Mark
import org.jetbrains.kotlinx.tictactoe.api.models.strategy.AutomatedMoveStrategy


/**
 * Represents a computer-controlled player.
 *
 * @param moveStrategy The strategy used by the computer to select moves.
 */
data class ComputerPlayer(
    override val name: String,
    override val mark: Mark,
    val moveStrategy: AutomatedMoveStrategy
) : Player
