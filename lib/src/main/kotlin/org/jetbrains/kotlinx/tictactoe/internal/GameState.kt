package org.jetbrains.kotlinx.tictactoe.internal

import org.jetbrains.kotlinx.tictactoe.api.board.Coordinate
import org.jetbrains.kotlinx.tictactoe.api.board.Mark
import org.jetbrains.kotlinx.tictactoe.api.engine.GameResult
import org.jetbrains.kotlinx.tictactoe.api.models.players.Player

internal data class GameState(
    private val board: Board,
    var currentPlayerIndex: Int,
    val players: List<Player>,
    internal var result: GameResult
) {
    companion object {
        internal fun initial(board: Board, players: List<Player>): GameState {
            return GameState(board, 0, players, GameResult.InProgress)
        }
    }

    fun setMove(coordinate: Coordinate, mark: Mark) {
        board.setCell(coordinate, mark)
    }

    fun setResult(result: GameResult) {
        this.result = result
    }

    fun setNextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size
    }

    fun boardAsString(): String {
        return board.toString()
    }

    override fun toString(): String {
        val sb = StringBuilder()
        sb.appendLine("Current player: ${players[currentPlayerIndex].name}")
        sb.appendLine("Game result: $result")
        sb.appendLine("Board:")
        sb.appendLine(board.toString())
        return sb.toString()
    }
}