package org.jetbrains.kotlinx.tictactoe.impl

import org.jetbrains.kotlinx.tictactoe.api.board.AlphanumericCoordinate
import org.jetbrains.kotlinx.tictactoe.api.board.Mark
import org.jetbrains.kotlinx.tictactoe.api.board.NumericCoordinate
import org.jetbrains.kotlinx.tictactoe.internal.Board
import org.jetbrains.kotlinx.tictactoe.internal.BoardSnapshotImpl
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BoardSnapshotTest {

    private lateinit var board: Board
    private lateinit var snapshot: BoardSnapshotImpl

    @BeforeEach
    fun setup() {
        board = Board(width = 3, height = 2, winLength = 3)
        snapshot = BoardSnapshotImpl(board.width, board.height, board.winLength, board.cells)
    }

    @Test
    fun `initial board cells should be empty`() {
        for (row in 0 until board.height) {
            for (col in 0 until board.width) {
                val coordinate = NumericCoordinate(row, col)
                assertNull(snapshot.getCell(coordinate))
                assertTrue(snapshot.isCellEmpty(coordinate))
                assertFalse(snapshot.isCellFull(coordinate))
            }
        }
        assertEquals(snapshot.getEmptyCells().size, board.cells.size)
    }

    @Test
    fun `withMark should place a mark correctly`() {
        val coordinate = NumericCoordinate(0, 1)
        val mark = Mark.X

        val newSnapshot = snapshot.withMark(coordinate, mark)
        // Original snapshot remains unchanged
        assertNull(snapshot.getCell(coordinate))

        // New snapshot has the mark
        assertEquals(mark, newSnapshot.getCell(coordinate))
        assertTrue(newSnapshot.isCellFull(coordinate))
        assertFalse(newSnapshot.isCellEmpty(coordinate))
    }

    @Test
    fun `getCell with row and column indices should match coordinate`() {
        snapshot = snapshot.withMark(NumericCoordinate(1, 2), Mark.O) as BoardSnapshotImpl
        assertEquals(Mark.O, snapshot.getCell(1, 2))
        assertEquals(Mark.O, snapshot.getCell(NumericCoordinate(1, 2)))
    }

    @Test
    fun `toArray should reflect current board state`() {
        snapshot = snapshot.withMark(NumericCoordinate(0, 0), Mark.X) as BoardSnapshotImpl
        snapshot = snapshot.withMark(NumericCoordinate(1, 2), Mark.O) as BoardSnapshotImpl

        val array = snapshot.toArray()
        assertEquals(Mark.X, array[0][0])
        assertEquals(Mark.O, array[1][2])
        assertNull(array[0][1])
    }

    @Test
    fun `toArray should reflect current board state with AlphanumericCoordinate`() {
        snapshot = snapshot.withMark(AlphanumericCoordinate('B', 3), Mark.O) as BoardSnapshotImpl
        snapshot = snapshot.withMark(AlphanumericCoordinate('A', 1), Mark.X) as BoardSnapshotImpl

        val array = snapshot.toArray()
        assertEquals(Mark.O, array[1][2])
        assertEquals(Mark.X, array[0][0])
        assertNull(array[0][1])
    }
}
