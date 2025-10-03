package org.jetbrains.kotlinx.tictactoe.api.board

/**
 * A coordinate represented with numeric indices directly.
 * Useful for internal calculations or AI strategies.
 */
data class NumericCoordinate(
    override val rowIndex: Int,
    override val columnIndex: Int
) : Coordinate