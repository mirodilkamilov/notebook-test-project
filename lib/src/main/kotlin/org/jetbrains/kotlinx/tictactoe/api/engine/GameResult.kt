package org.jetbrains.kotlinx.tictactoe.api.engine

import org.jetbrains.kotlinx.tictactoe.api.models.players.Player

sealed class GameResult {
    object InProgress : GameResult()
    data class Winner(val player: Player) : GameResult()
    object Draw : GameResult()

    override fun toString(): String = when (this) {
        GameResult.InProgress -> "In progress"
        is GameResult.Winner -> "Winner: ${player.name}"
        GameResult.Draw -> "Draw"
    }
}