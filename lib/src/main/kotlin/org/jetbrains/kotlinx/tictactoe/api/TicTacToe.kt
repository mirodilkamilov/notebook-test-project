package org.jetbrains.kotlinx.tictactoe.api

import org.jetbrains.kotlinx.tictactoe.api.TicTacToe.Companion.builder
import org.jetbrains.kotlinx.tictactoe.api.board.Coordinate
import org.jetbrains.kotlinx.tictactoe.api.engine.GameBuilder
import org.jetbrains.kotlinx.tictactoe.api.engine.GameResult
import org.jetbrains.kotlinx.tictactoe.api.engine.MoveResult
import org.jetbrains.kotlinx.tictactoe.api.models.Move
import org.jetbrains.kotlinx.tictactoe.api.models.players.ComputerPlayer
import org.jetbrains.kotlinx.tictactoe.api.models.players.Player
import org.jetbrains.kotlinx.tictactoe.internal.GameEngine
import org.jetbrains.kotlinx.tictactoe.internal.exceptions.InvalidPlayerMoveException


/**
 * Main Tic-Tac-Toe game class.
 *
 * Provides an interface to play a game between human and/or computer players.
 * Handles move execution, turn management, and game state tracking.
 *
 * Use [builder] to configure and create a game instance.
 */
class TicTacToe internal constructor(
    private val engine: GameEngine
) {
    companion object {
        /**
         * Returns a [GameBuilder] to configure and create a Tic-Tac-Toe game.
         */
        fun builder() = GameBuilder()
    }

    /**
     * Makes a move at the specified coordinate for a human player.
     *
     * Automatically executes any pending computer moves after the human move.
     *
     * @param coordinate The cell to place the player's mark
     * @return Result of the move attempt
     * @throws IllegalStateException if the current player is a computer
     */
    fun makeMove(coordinate: Coordinate): MoveResult {
        // Validate current player is human
        if (engine.currentPlayer() is ComputerPlayer) {
            throw InvalidPlayerMoveException(
                "Cannot call makeMove() when current player is a computer. " +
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

    /**
     * Returns the current player whose turn it is.
     */
    fun currentPlayer(): Player = engine.currentPlayer()

    /**
     * Returns the current game result.
     */
    fun result(): GameResult = engine.result()

    /**
     * Checks whether the game has finished.
     */
    fun isGameOver(): Boolean = engine.isGameOver()

    /**
     * Returns a string representation of the current board state.
     */
    fun boardAsString(): String = engine.boardAsString()

    /**
     * Returns the list of moves made so far.
     */
    fun moveHistory(): List<Move> = engine.moveHistory()

    /**
     * Returns a detailed string representation of the game, including:
     * - Current player
     * - Game result
     * - Board state
     * - Move history
     */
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

    /**
     * Executes computer moves until it is a human's turn or the game ends.
     * Called automatically after human moves.
     */
    private fun executeComputerMovesIfNeeded() {
        while (!isGameOver() && engine.currentPlayer() is ComputerPlayer) {
            engine.executeComputerMove()
        }
    }
}
