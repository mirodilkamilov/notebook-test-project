package org.jetbrains.kotlinx.tictactoe.api.models.players

import java.util.*

data class HumanPlayer(
    override val id: String = UUID.randomUUID().toString(),
    override val name: String,
    override val mark: String = "" // default empty for automatic assignment
) : Player {
    override fun copy(mark: String): Player {
        return HumanPlayer(this.id, this.name, mark)
    }

}
