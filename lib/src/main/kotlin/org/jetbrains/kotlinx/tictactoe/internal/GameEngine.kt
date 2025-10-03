package org.jetbrains.kotlinx.tictactoe.internal

import org.jetbrains.kotlinx.tictactoe.api.board.Coordinate
import org.jetbrains.kotlinx.tictactoe.api.engine.GameResult
import org.jetbrains.kotlinx.tictactoe.api.engine.MoveResult
import org.jetbrains.kotlinx.tictactoe.api.models.Move
import org.jetbrains.kotlinx.tictactoe.api.models.players.ComputerPlayer
import org.jetbrains.kotlinx.tictactoe.api.models.players.Player
import org.jetbrains.kotlinx.tictactoe.internal.exceptions.InvalidPlayerMoveException

internal class GameEngine(
    private var board: Board,
    private var players: List<Player>
) {
    private var currentState = GameState.initial(board, players)
    private var currentPlayer = players[currentState.currentPlayerIndex]
        get() = players[currentState.currentPlayerIndex]
    private val moveHistory = mutableListOf<Move>()
    private val winDetector = WinDetector(board, players)

    fun currentPlayer(): Player {
        return currentPlayer
    }

    fun executeMove(coordinate: Coordinate): MoveResult {
        if (isGameOver()) {
            return MoveResult.GameAlreadyFinished
        }

        if (!isValidCoordinate(coordinate)) {
            return MoveResult.InvalidCoordinate
        }

        if (board.isCellFull(coordinate)) {
            return MoveResult.CellOccupied
        }

        // Execute the move
        moveHistory.add(Move(currentPlayer, coordinate))
        currentState.setMove(coordinate, currentPlayer.mark)

        // Check for game end
        val result = winDetector.checkResult()
        currentState.setResult(result)

        // Switch turn if game continues
        if (result == GameResult.InProgress) {
            currentState.setNextPlayer()
        }

        return MoveResult.Success
    }

    fun executeComputerMove(): Coordinate {
        val currentPlayer = currentPlayer() as? ComputerPlayer
            ?: throw InvalidPlayerMoveException("Current player is not a computer")

        val coordinate = currentPlayer.moveStrategy.selectMove(board.toBoardSnapshot())
        executeMove(coordinate)

        return coordinate
    }

    fun result(): GameResult {
        return currentState.result
    }

    fun isGameOver(): Boolean = currentState.result != GameResult.InProgress

    fun boardAsString(): String = currentState.boardAsString()

    fun moveHistory(): List<Move> = moveHistory.toList()

    private fun isValidCoordinate(coordinate: Coordinate): Boolean {
        return coordinate.rowIndex in 0 until board.width &&
                coordinate.columnIndex in 0 until board.height
    }

}