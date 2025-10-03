package org.jetbrains.kotlinx.tictactoe.api.engine

import org.jetbrains.kotlinx.tictactoe.api.models.players.Player

/**
 * Represents the result of a Tic-Tac-Toe game.
 */
sealed class GameResult {

    /** The game is still in progress. */
    object InProgress : GameResult()

    /** A player has won the game. */
    data class Winner(val player: Player) : GameResult()

    /** The game ended in a draw. */
    object Draw : GameResult()

    /** Provides a human-readable string representation of the result. */
    override fun toString(): String = when (this) {
        GameResult.InProgress -> "In progress"
        is GameResult.Winner -> "Winner: ${player.name}"
        GameResult.Draw -> "Draw"
    }
}