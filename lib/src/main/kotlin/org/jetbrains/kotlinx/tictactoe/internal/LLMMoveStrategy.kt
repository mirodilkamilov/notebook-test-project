package org.jetbrains.kotlinx.tictactoe.internal

import org.jetbrains.kotlinx.tictactoe.api.board.BoardSnapshot
import org.jetbrains.kotlinx.tictactoe.api.board.Coordinate
import org.jetbrains.kotlinx.tictactoe.api.models.strategy.AutomatedMoveStrategy

class LLMMoveStrategy : AutomatedMoveStrategy {
    override fun selectMove(boardSnapshot: BoardSnapshot): Coordinate {
        TODO("Not yet implemented")
    }
}