package org.jetbrains.kotlinx.tictactoe.api.models.strategy

import org.jetbrains.kotlinx.tictactoe.api.board.BoardSnapshot
import org.jetbrains.kotlinx.tictactoe.api.board.Coordinate

/**
 * Represents a strategy for automated (computer) players.
 * Implementations decide which move to make given a board snapshot.
 */
interface AutomatedMoveStrategy {

    /**
     * Selects a move to play on the given board snapshot.
     *
     * @param boardSnapshot the current state of the board
     * @return the coordinate of the selected move
     */
    fun selectMove(boardSnapshot: BoardSnapshot): Coordinate
}