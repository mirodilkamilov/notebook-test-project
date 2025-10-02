package org.jetbrains.kotlinx.tictactoe.api.board

class Board(
    val width: Int = 3,
    val height: Int = 3,
    val winLength: Int = 3 // win length condition (vertical, horizontal, diagonal)
) {
    init {
        require(width > 0 && height > 0 && winLength > 0) { "Board width, height, winLength must be positive" }
        require(winLength <= width || winLength <= height) { "winLength cannot be larger than both width and height of the board" }
    }

    private var cells: Array<Mark?> = arrayOfNulls(width * height)

    fun getCell(coordinate: Coordinate): Mark? {
        return cells[coordinate.toIndex(width)]
    }

    fun setCell(coordinate: Coordinate): Unit {
        TODO()
    }

    fun isCellMarked(coordinate: Coordinate): Boolean {
        return !isCellEmpty(coordinate)
    }

    fun isCellEmpty(coordinate: Coordinate): Boolean {
        return cells[coordinate.toIndex(width)] == null
    }

    fun getCells(): Array<Mark?> {
        return cells
    }

    fun getEmptyCells(): Array<Mark?> {
        return cells.filter { it == null }.toTypedArray()
    }

    override fun toString(): String {
        return TODO()
    }

    fun toMarkdown(): String {
        return TODO()
    }
}