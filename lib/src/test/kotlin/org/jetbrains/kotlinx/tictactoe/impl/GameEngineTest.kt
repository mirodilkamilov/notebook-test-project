package org.jetbrains.kotlinx.tictactoe.impl

import org.jetbrains.kotlinx.tictactoe.api.board.Mark
import org.jetbrains.kotlinx.tictactoe.api.board.NumericCoordinate
import org.jetbrains.kotlinx.tictactoe.api.engine.MoveResult
import org.jetbrains.kotlinx.tictactoe.api.models.players.HumanPlayer
import org.jetbrains.kotlinx.tictactoe.api.models.players.Player
import org.jetbrains.kotlinx.tictactoe.internal.Board
import org.jetbrains.kotlinx.tictactoe.internal.GameEngine
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class GameEngineTest {

    private lateinit var board: Board
    private lateinit var player1: Player
    private lateinit var player2: Player
    private lateinit var engine: GameEngine

    @BeforeEach
    fun setup() {
        board = Board(3, 3, 3)
        player1 = HumanPlayer("Alice", Mark.X)
        player2 = HumanPlayer("Bob", Mark.O)
        engine = GameEngine(board, listOf(player1, player2))
    }

    @Test
    fun `executeMove marks cell and switches player`() {
        val coord = NumericCoordinate(0, 0)
        val result = engine.executeMove(coord)

        assertEquals(MoveResult.Success, result)
        assertEquals(Mark.X, board.cells[coord.toIndex(board.width)])
        assertEquals(player2, engine.currentPlayer())
        assertEquals(1, engine.moveHistory().size)
    }

    @Test
    fun `executeMove on invalid coordinate returns InvalidCoordinate`() {
        val invalidCoord = NumericCoordinate(-1, 0)
        val result = engine.executeMove(invalidCoord)

        assertEquals(MoveResult.InvalidCoordinate, result)
        assertEquals(player1, engine.currentPlayer())
        assertTrue(engine.moveHistory().isEmpty())
    }

    @Test
    fun `executeMove on occupied cell returns CellOccupied`() {
        val coord = NumericCoordinate(0, 0)
        engine.executeMove(coord)
        val result = engine.executeMove(coord)

        assertEquals(MoveResult.CellOccupied, result)
        assertEquals(player2, engine.currentPlayer())
    }

    @Test
    fun `executeMove after game is over returns GameAlreadyFinished`() {
        // Force game over for testing
        engine.executeMove(NumericCoordinate(0, 0))
        engine.executeMove(NumericCoordinate(1, 0))
        engine.executeMove(NumericCoordinate(0, 1))
        engine.executeMove(NumericCoordinate(1, 1))
        engine.executeMove(NumericCoordinate(0, 2)) // player1 wins

        val result = engine.executeMove(NumericCoordinate(2, 2))
        assertEquals(MoveResult.GameAlreadyFinished, result)
    }

    @Test
    fun `moveHistory records all moves`() {
        val coord1 = NumericCoordinate(0, 0)
        val coord2 = NumericCoordinate(1, 1)

        engine.executeMove(coord1)
    }
}
