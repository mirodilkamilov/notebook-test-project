package org.jetbrains.kotlinx.tictactoe.api

import org.jetbrains.kotlinx.tictactoe.api.engine.GameBuilder
import org.jetbrains.kotlinx.tictactoe.internal.GameEngine

class TicTacToe internal constructor(
    private val engine: GameEngine
) {
    companion object {
        fun builder() = GameBuilder()
    }
}