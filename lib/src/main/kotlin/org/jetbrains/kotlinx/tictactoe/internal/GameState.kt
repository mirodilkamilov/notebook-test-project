package org.jetbrains.kotlinx.tictactoe.internal

import org.jetbrains.kotlinx.tictactoe.api.board.Board
import org.jetbrains.kotlinx.tictactoe.api.engine.GameResult
import org.jetbrains.kotlinx.tictactoe.api.models.players.Player
import java.util.*

data class GameState(
    val gameId: String = UUID.randomUUID().toString(),
    private var board: Board,
    private var currentPlayer: Player,
    private var gameResult: GameResult
) {

}