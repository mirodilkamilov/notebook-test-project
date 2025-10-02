package org.jetbrains.kotlinx.tictactoe.internal

import org.jetbrains.kotlinx.tictactoe.api.board.Board
import org.jetbrains.kotlinx.tictactoe.api.board.Coordinate
import org.jetbrains.kotlinx.tictactoe.api.engine.GameResult
import org.jetbrains.kotlinx.tictactoe.api.engine.MoveResult
import org.jetbrains.kotlinx.tictactoe.api.models.players.Player
import java.util.*

class GameEngine(
    val gameId: String = UUID.randomUUID().toString(),
    val board: Board,
    private var players: List<Player>,
    private val gameState: GameState = GameState(
        board = board,
        currentPlayer = players.first(),
        gameResult = GameResult.InProgress
    )
) {
    fun addPlayer(player: Player): Unit {
        TODO()
    }

    fun currentPlayer(): Player {
        TODO()
    }

    fun move(player: Player, coordinate: Coordinate): MoveResult {
        TODO()
    }

    fun reset(): Unit {
        TODO()
    }

    private fun checkWinCondition(gameState: GameState, winLength: Int): GameResult {
        TODO()
    }
}