package org.jetbrains.kotlinx.tictactoe.api.board

interface Coordinate {
    fun toIndex(boardWidth: Int): Int
}