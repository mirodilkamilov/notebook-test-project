package org.jetbrains.kotlinx.tictactoe.api.engine

/**
 * Represents the result of attempting to make a move.
 */
sealed class MoveResult {

    /** The move was successful. */
    object Success : MoveResult()

    /** The specified coordinate is invalid (out of bounds). */
    object InvalidCoordinate : MoveResult()

    /** The cell at the specified coordinate is already occupied. */
    object CellOccupied : MoveResult()

    /** The game has already finished and no moves can be made. */
    object GameAlreadyFinished : MoveResult()
}