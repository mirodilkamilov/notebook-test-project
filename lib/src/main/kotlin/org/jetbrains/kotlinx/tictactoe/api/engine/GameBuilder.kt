package org.jetbrains.kotlinx.tictactoe.api.engine

import org.jetbrains.kotlinx.tictactoe.api.TicTacToe
import org.jetbrains.kotlinx.tictactoe.api.models.players.Player
import org.jetbrains.kotlinx.tictactoe.internal.Board
import org.jetbrains.kotlinx.tictactoe.internal.GameEngine

/**
 * Builder class for creating a TicTacToe game instance.
 * Allows specifying the board size and players.
 */
class GameBuilder() {
    private var player1: Player? = null
    private var player2: Player? = null
    private var board: Board? = null

    /**
     * Sets the board size for the game.
     *
     * @param width number of columns
     * @param height number of rows
     * @param winLength consecutive marks needed to win (default 3)
     * @return this builder for chaining
     */
    fun withBoardSize(width: Int, height: Int, winLength: Int = 3): GameBuilder {
        this.board = Board(width, height, winLength)
        return this
    }

    /**
     * Sets the two players for the game.
     *
     * @return this builder for chaining
     */
    fun withPlayers(player1: Player, player2: Player): GameBuilder {
        this.player1 = player1
        this.player2 = player2
        return this
    }

    /**
     * Builds the TicTacToe game instance.
     * Throws an exception if players or board are not initialized.
     */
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