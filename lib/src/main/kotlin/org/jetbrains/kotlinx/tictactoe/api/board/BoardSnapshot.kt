package org.jetbrains.kotlinx.tictactoe.api.board

/**
 * Represents a read-only snapshot of a Tic-Tac-Toe board.
 * Provides access to the board state and allows creating new
 * snapshots with moves applied.
 */
interface BoardSnapshot {

    /** Number of columns on the board. */
    val width: Int

    /** Number of rows on the board. */
    val height: Int

    /** Number of consecutive marks required to win the game. */
    val winLength: Int

    /**
     * Returns the mark at the given coordinate, or null if the cell is empty.
     */
    fun getCell(coordinate: Coordinate): Mark?

    /**
     * Returns the mark at the specified row and column, or null if empty.
     */
    fun getCell(rowIndex: Int, columnIndex: Int): Mark?

    /**
     * Checks whether the cell at the given coordinate is empty.
     */
    fun isCellEmpty(coordinate: Coordinate): Boolean

    /**
     * Checks whether the cell at the given coordinate is occupied.
     */
    fun isCellFull(coordinate: Coordinate): Boolean

    /**
     * Returns an array of all empty cells. Each element is null.
     */
    fun getEmptyCells(): Array<Mark?>

    /**
     * Returns a 2D array representing the board state.
     * Rows correspond to the first dimension, columns to the second.
     * Null indicates an empty cell.
     */
    fun toArray(): Array<Array<Mark?>>

    /**
     * Returns a new BoardSnapshot with the specified mark applied at the given coordinate.
     * The original snapshot remains unchanged.
     */
    fun withMark(coordinate: Coordinate, mark: Mark): BoardSnapshot
}
