package org.jetbrains.kotlinx.tictactoe.api.models.players


sealed interface Player {
    val id: String
    val name: String
    val mark: String

    fun copy(mark: String): Player
}