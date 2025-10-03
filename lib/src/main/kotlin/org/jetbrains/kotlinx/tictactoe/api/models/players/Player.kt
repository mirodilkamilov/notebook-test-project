package org.jetbrains.kotlinx.tictactoe.api.models.players

import org.jetbrains.kotlinx.tictactoe.api.board.Mark


sealed interface Player {
    val name: String
    val mark: Mark

    fun copy(mark: Mark): Player
}