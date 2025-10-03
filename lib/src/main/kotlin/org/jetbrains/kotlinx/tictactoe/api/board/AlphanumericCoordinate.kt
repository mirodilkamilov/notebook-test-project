package org.jetbrains.kotlinx.tictactoe.api.board

/**
 * A coordinate represented in alphanumeric form (e.g., "A1", "B3").
 * Converts letters to row indices and numbers to column indices.
 */
data class AlphanumericCoordinate(
    val letter: Char,
    val number: Int
) : Coordinate {

    /** Zero-based row index derived from the letter ('A' -> 0). */
    override val rowIndex: Int get() = letter.uppercaseChar() - 'A'

    /** Zero-based column index derived from the number (1 -> 0). */
    override val columnIndex: Int get() = number - 1

    /**
     * Converts the coordinate back to alphanumeric notation, e.g., "A1".
     */
    fun toAlphanumeric(): String = "${letter.uppercaseChar()}$number"
}