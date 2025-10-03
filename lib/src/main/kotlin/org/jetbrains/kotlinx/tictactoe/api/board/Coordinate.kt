package org.jetbrains.kotlinx.tictactoe.api.board

interface Coordinate {
    val rowIndex: Int
    val columnIndex: Int

    fun toIndex(boardWidth: Int): Int = rowIndex * boardWidth + columnIndex
}