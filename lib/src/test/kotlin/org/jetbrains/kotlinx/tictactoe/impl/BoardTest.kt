package org.jetbrains.kotlinx.tictactoe.impl

import org.jetbrains.kotlinx.tictactoe.api.board.Mark
import org.jetbrains.kotlinx.tictactoe.api.board.NumericCoordinate
import org.jetbrains.kotlinx.tictactoe.internal.Board
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class BoardTest {

    @Test
    fun `board initializes correctly with default size`() {
        val board = Board()
        assertEquals(3, board.width)
        assertEquals(3, board.height)
        assertEquals(3, board.winLength)
        assertEquals(9, board.cells.size)
        assertTrue(board.cells.all { it == null })
    }

    @Test
    fun `board rejects invalid dimensions`() {
        assertThrows<IllegalArgumentException> { Board(width = 0, height = 3) }
        assertThrows<IllegalArgumentException> { Board(width = 3, height = -1) }
        assertThrows<IllegalArgumentException> { Board(width = 12, height = 3) }
        assertThrows<IllegalArgumentException> { Board(width = 3, height = 12) }
    }

    @Test
    fun `board rejects invalid win length`() {
        assertThrows<IllegalArgumentException> { Board(width = 3, height = 3, winLength = 4) }
        assertDoesNotThrow { Board(width = 3, height = 3, winLength = 3) }
    }

    @Test
    fun `setCell marks the correct cell`() {
        val board = Board(3, 3)
        val coordinate = NumericCoordinate(1, 1) // middle
        assertTrue(board.isCellEmpty(coordinate))

        board.setCell(coordinate, Mark.X)

        assertFalse(board.isCellEmpty(coordinate))
        assertTrue(board.isCellFull(coordinate))
        assertEquals(Mark.X, board.cells[coordinate.toIndex(board.width)])
    }

    @Test
    fun `setCell can overwrite existing mark`() {
        val board = Board(3, 3)
        val coordinate = NumericCoordinate(0, 0)

        board.setCell(coordinate, Mark.X)
        assertEquals(Mark.X, board.cells[coordinate.toIndex(board.width)])

        board.setCell(coordinate, Mark.O)
        assertEquals(Mark.O, board.cells[coordinate.toIndex(board.width)])
    }

    @Test
    fun `toBoardSnapshot preserves dimensions and marks`() {
        val board = Board(3, 3)
        val coordinate = NumericCoordinate(2, 2)
        board.setCell(coordinate, Mark.O)

        val snapshot = board.toBoardSnapshot()

        assertEquals(3, snapshot.width)
        assertEquals(3, snapshot.height)
        assertEquals(3, snapshot.winLength)
        assertEquals(Mark.O, snapshot.getCell(coordinate))
    }
}
