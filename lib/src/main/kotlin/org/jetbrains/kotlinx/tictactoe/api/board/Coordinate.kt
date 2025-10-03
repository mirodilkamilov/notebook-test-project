package org.jetbrains.kotlinx.tictactoe.api.board

/**
 * Represents a position on a Tic-Tac-Toe board.
 * Provides row and column indices and a method to convert
 * the coordinate to a linear index in a 1D array.
 */
interface Coordinate {
    /** Zero-based row index of the coordinate. */
    val rowIndex: Int

    /** Zero-based column index of the coordinate. */
    val columnIndex: Int

    /**
     * Converts the coordinate to a linear index for a 1D array representation
     * of a board with the given width.
     *
     * @param boardWidth number of columns in the board
     * @return linear index corresponding to this coordinate
     */
    fun toIndex(boardWidth: Int): Int = rowIndex * boardWidth + columnIndex
}