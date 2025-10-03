package org.jetbrains.kotlinx.tictactoe.api

import org.jetbrains.kotlinx.tictactoe.api.board.Coordinate
import org.jetbrains.kotlinx.tictactoe.api.engine.GameBuilder
import org.jetbrains.kotlinx.tictactoe.api.engine.GameResult
import org.jetbrains.kotlinx.tictactoe.api.engine.MoveResult
import org.jetbrains.kotlinx.tictactoe.api.models.Move
import org.jetbrains.kotlinx.tictactoe.api.models.players.ComputerPlayer
import org.jetbrains.kotlinx.tictactoe.api.models.players.Player
import org.jetbrains.kotlinx.tictactoe.internal.GameEngine

class TicTacToe internal constructor(
    private val engine: GameEngine
) {
    companion object {
        fun builder() = GameBuilder()
    }

    fun makeMove(coordinate: Coordinate): MoveResult {
        // Validate current player is human
        if (engine.currentPlayer() is ComputerPlayer) {
            throw IllegalStateException(
                "Cannot call makeMove() when current player is Computer. " +
                        "Computer moves execute automatically."
            )
        }

        // Execute human move
        val result = engine.executeMove(coordinate)

        // After human moves, execute any pending computer moves
        if (result == MoveResult.Success) {
            executeComputerMovesIfNeeded()
        }

        return result
    }

    private fun executeComputerMovesIfNeeded() {
        while (!isGameOver() && engine.currentPlayer() is ComputerPlayer) {
            engine.executeComputerMove()
        }
    }

    fun currentPlayer(): Player = engine.currentPlayer()

    fun result(): GameResult = engine.result()

    fun isGameOver(): Boolean = engine.isGameOver()

    fun boardAsString(): String = engine.boardAsString()

    fun moveHistory(): List<Move> = engine.moveHistory()

    override fun toString(): String {
        val sb = StringBuilder()
        sb.appendLine("Current player: ${currentPlayer().name}")
        sb.appendLine("Game result: ${result()}")
        sb.appendLine("Board state:")
        sb.appendLine(boardAsString())

        val moves = moveHistory()
        if (moves.isNotEmpty()) {
            sb.appendLine("Move history:")
            moves.forEachIndexed { index, move ->
                sb.appendLine("${index + 1}. ${move.player.name} -> (${move.coordinate.rowIndex}, ${move.coordinate.columnIndex})")
            }
        } else {
            sb.appendLine("No moves made yet.")
        }

        return sb.toString()
    }

}