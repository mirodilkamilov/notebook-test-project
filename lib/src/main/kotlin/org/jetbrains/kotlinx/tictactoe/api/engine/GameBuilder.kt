package org.jetbrains.kotlinx.tictactoe.api.engine

import org.jetbrains.kotlinx.tictactoe.api.TicTacToe
import org.jetbrains.kotlinx.tictactoe.api.models.players.Player
import org.jetbrains.kotlinx.tictactoe.internal.Board
import org.jetbrains.kotlinx.tictactoe.internal.GameEngine

class GameBuilder() {
    private var player1: Player? = null
    private var player2: Player? = null
    private var board: Board? = null

    fun withBoardSize(width: Int, height: Int, winLength: Int = 3): GameBuilder {
        this.board = Board(width, height, winLength)
        return this
    }

    fun withPlayers(player1: Player, player2: Player): GameBuilder {
        this.player1 = player1
        this.player2 = player2
        return this
    }

    fun build(): TicTacToe {
        require(player1 != null && player2 != null) { "Players must be initialised before building" }
        require(board != null) { "Board must be initialised before building" }

        val engine = GameEngine(
            board ?: Board(),
            listOf(player1!!, player2!!)
        )

        return TicTacToe(engine)
    }
}