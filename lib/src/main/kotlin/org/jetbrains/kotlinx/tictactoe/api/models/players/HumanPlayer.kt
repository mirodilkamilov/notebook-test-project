package org.jetbrains.kotlinx.tictactoe.api.models.players

import org.jetbrains.kotlinx.tictactoe.api.board.Mark


/**
 * Represents a human player.
 */
data class HumanPlayer(
    override val name: String,
    override val mark: Mark
) : Player
