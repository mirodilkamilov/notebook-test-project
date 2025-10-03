package org.jetbrains.kotlinx.tictactoe.internal

import org.jetbrains.kotlinx.tictactoe.api.board.BoardSnapshot
import org.jetbrains.kotlinx.tictactoe.api.board.Coordinate
import org.jetbrains.kotlinx.tictactoe.api.board.Mark

internal data class Board(
    val width: Int = 3,
    val height: Int = 3,
    val winLength: Int = 3, // win length condition (vertical, horizontal, diagonal)
    val cells: Array<Mark?> = arrayOfNulls(width * height)
) {
    init {
        require(width > 0 && height > 0 && winLength > 0) { "Board width, height, winLength must be positive" }
        require(width < 11 && height < 11) { "Only board sizes with less than 11 supported" }
        require(winLength <= width || winLength <= height) { "winLength cannot be larger than both width and height of the board" }
    }


    fun getCell(coordinate: Coordinate): Mark? {
        return cells[coordinate.toIndex(width)]
    }

    fun setCell(coordinate: Coordinate, mark: Mark) {
        cells[coordinate.toIndex(width)] = mark
    }

    fun isCellEmpty(coordinate: Coordinate): Boolean {
        return cells[coordinate.toIndex(width)] == null
    }

    fun isCellFull(coordinate: Coordinate): Boolean {
        return !isCellEmpty(coordinate)
    }

    fun toBoardSnapshot(): BoardSnapshot {
        return BoardSnapshotImpl(width, height, winLength, cells)
    }

    fun getEmptyCells(): Array<Mark?> {
        return cells.filter { it == null }.toTypedArray()
    }

    override fun toString(): String {
        val sb = StringBuilder()
        for (y in 0 until height) {
            for (x in 0 until width) {
                val mark = cells[y * width + x]
                sb.append(mark?.toString() ?: " ") // blank for empty cell
                if (x != width - 1) sb.append("|")
            }
            sb.appendLine()
            if (y != height - 1) {
                sb.appendLine("-".repeat(width * 2 - 1)) // separator line
            }
        }
        return sb.toString()
    }

    fun toMarkdown(): String {
        val sb = StringBuilder()
        for (y in 0 until height) {
            sb.append("|")
            for (x in 0 until width) {
                val mark = cells[y * width + x]
                sb.append(mark?.toString() ?: " ")
                sb.append("|")
            }
            sb.appendLine()
        }
        return sb.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Board

        if (width != other.width) return false
        if (height != other.height) return false
        if (winLength != other.winLength) return false
        if (!cells.contentEquals(other.cells)) return false

        return true
    }

    override fun hashCode(): Int {
        var result = width
        result = 31 * result + height
        result = 31 * result + winLength
        result = 31 * result + cells.contentHashCode()
        return result
    }
}