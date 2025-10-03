package org.jetbrains.kotlinx.tictactoe.internal

import org.jetbrains.kotlinx.tictactoe.api.board.BoardSnapshot
import org.jetbrains.kotlinx.tictactoe.api.board.Coordinate
import org.jetbrains.kotlinx.tictactoe.api.board.Mark

internal class BoardSnapshotImpl(
    override val width: Int,
    override val height: Int,
    override val winLength: Int,
    private val cells: Array<Mark?> = Array(width * height) { null }
) : BoardSnapshot {

    override fun getCell(coordinate: Coordinate): Mark? =
        cells[coordinate.toIndex(width)]

    override fun getCell(
        rowIndex: Int,
        columnIndex: Int
    ): Mark? {
        return cells[rowIndex * width + columnIndex]
    }

    override fun isCellEmpty(coordinate: Coordinate): Boolean =
        getCell(coordinate) == null

    override fun isCellFull(coordinate: Coordinate): Boolean =
        !isCellEmpty(coordinate)

    override fun getEmptyCells(): Array<Mark?> {
        return cells.filter { it == null }.toTypedArray()
    }

    override fun toArray(): Array<Array<Mark?>> {
        return Array(height) { row ->
            Array(width) { col ->
                getCell(row, col)
            }
        }
    }

    override fun withMark(coordinate: Coordinate, mark: Mark): BoardSnapshot {
        val newCells = cells.clone()
        newCells[coordinate.toIndex(width)] = mark
        return BoardSnapshotImpl(width, height, winLength, newCells)
    }
}
