package org.jetbrains.kotlinx.tictactoe.api.board

data class NumericCoordinate(
    override val rowIndex: Int,
    override val columnIndex: Int
) : Coordinate