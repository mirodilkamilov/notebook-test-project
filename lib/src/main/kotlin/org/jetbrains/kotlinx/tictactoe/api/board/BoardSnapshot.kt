package org.jetbrains.kotlinx.tictactoe.api.board

interface BoardSnapshot {
    val width: Int
    val height: Int
    val winLength: Int

    fun getCell(coordinate: Coordinate): Mark?
    fun getCell(rowIndex: Int, columnIndex: Int): Mark?
    fun isCellEmpty(coordinate: Coordinate): Boolean
    fun isCellFull(coordinate: Coordinate): Boolean
    fun getEmptyCells(): Array<Mark?>

    fun toArray(): Array<Array<Mark?>>

    fun withMark(coordinate: Coordinate, mark: Mark): BoardSnapshot
}
