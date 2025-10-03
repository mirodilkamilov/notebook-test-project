package org.jetbrains.kotlinx.tictactoe.api.models.strategy

import org.jetbrains.kotlinx.tictactoe.api.board.BoardSnapshot
import org.jetbrains.kotlinx.tictactoe.api.board.Coordinate
import org.jetbrains.kotlinx.tictactoe.api.board.NumericCoordinate

/**
 * A simple strategy that selects a random empty cell on the board.
 */
class RandomMoveStrategy : AutomatedMoveStrategy {
    override fun selectMove(boardSnapshot: BoardSnapshot): Coordinate {
        val cellsArray = boardSnapshot.toArray()
        val emptyCoordinates = mutableListOf<Coordinate>()

        for (row in cellsArray.indices) {
            for (col in cellsArray[row].indices) {
                if (cellsArray[row][col] == null) {
                    emptyCoordinates.add(NumericCoordinate(row, col))
                }
            }
        }

        if (emptyCoordinates.isEmpty()) {
            throw IllegalStateException("No empty cells available to make a move")
        }

        // Select one empty coordinate at random
        return emptyCoordinates.random()
    }
}