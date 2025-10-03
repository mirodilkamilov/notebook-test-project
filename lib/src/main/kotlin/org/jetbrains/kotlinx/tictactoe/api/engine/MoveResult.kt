package org.jetbrains.kotlinx.tictactoe.api.engine

sealed class MoveResult {
    object Success : MoveResult()
    object InvalidCoordinate : MoveResult()
    object CellOccupied : MoveResult()
    object GameAlreadyFinished : MoveResult()
}