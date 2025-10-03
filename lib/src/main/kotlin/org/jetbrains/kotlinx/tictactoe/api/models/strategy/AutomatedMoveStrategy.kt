package org.jetbrains.kotlinx.tictactoe.api.models.strategy

import org.jetbrains.kotlinx.tictactoe.api.board.BoardSnapshot
import org.jetbrains.kotlinx.tictactoe.api.board.Coordinate

interface AutomatedMoveStrategy {
    fun selectMove(boardSnapshot: BoardSnapshot): Coordinate
}