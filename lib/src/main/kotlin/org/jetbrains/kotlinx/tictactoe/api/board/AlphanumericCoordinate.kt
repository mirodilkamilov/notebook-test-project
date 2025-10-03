package org.jetbrains.kotlinx.tictactoe.api.board

data class AlphanumericCoordinate(val letter: Char, val number: Int) : Coordinate {
    override val rowIndex: Int get() = letter.uppercaseChar() - 'A'
    override val columnIndex: Int get() = number - 1

    fun toAlphanumeric(): String = "${letter.uppercaseChar()}$number"
}