package org.jetbrains.kotlinx.tictactoe.api.engine

import org.jetbrains.kotlinx.tictactoe.api.board.Mark
import org.jetbrains.kotlinx.tictactoe.api.models.players.HumanPlayer
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class GameBuilderTest {

    private val player1 = HumanPlayer("Alice", Mark.X)
    private val player2 = HumanPlayer("Bob", Mark.O)

    @Test
    fun `building without players should throw exception`() {
        val builder = GameBuilder().withBoardSize(3, 3)
        val exception = assertThrows<IllegalArgumentException> { builder.build() }
        assertEquals("Players must be initialised before building", exception.message)
    }

    @Test
    fun `building without board should throw exception`() {
        val builder = GameBuilder().withPlayers(player1, player2)
        val exception = assertThrows<IllegalArgumentException> { builder.build() }
        assertEquals("Board must be initialised before building", exception.message)
    }

    @Test
    fun `building with default board size and players succeeds`() {
        val builder = GameBuilder()
            .withBoardSize(3, 3)
            .withPlayers(player1, player2)

        val game = builder.build()
        assertNotNull(game)
        assertEquals(player1, game.currentPlayer())
    }

    @Test
    fun `building with custom board size sets correct dimensions`() {
        val width = 4
        val height = 5
        val winLength = 4

        val builder = GameBuilder()
            .withBoardSize(width, height, winLength)
            .withPlayers(player1, player2)

        val game = builder.build()
        val boardStr = game.boardAsString()

        // Simple sanity check: board string contains expected number of rows
        val rows = boardStr.lines().filter { it.isNotBlank() }
        assertEquals(height, rows.size)
    }

    @Test
    fun `builder returns the same instance for chaining`() {
        val builder = GameBuilder()
        val returned = builder.withBoardSize(3, 3)
        assertSame(builder, returned)
    }
}
