package org.jetbrains.kotlinx.tictactoe.api.models.players

import org.jetbrains.kotlinx.tictactoe.api.board.Mark


/**
 * Represents a player in the Tic-Tac-Toe game.
 * Can be either a human or a computer player.
 */
sealed interface Player {

    /** The player's display name. */
    val name: String

    /** The mark (X or O) used by this player. */
    val mark: Mark
}