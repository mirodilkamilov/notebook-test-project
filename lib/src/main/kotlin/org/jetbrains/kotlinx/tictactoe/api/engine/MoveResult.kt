package org.jetbrains.kotlinx.tictactoe.api.engine

sealed class MoveResult {
    object Success : MoveResult()
    object InvalidMove : MoveResult()
    object GameAlreadyFinished : MoveResult()
}