package org.jetbrains.kotlinx.tictactoe.api.models.players

import org.jetbrains.kotlinx.tictactoe.api.board.Mark

data class HumanPlayer(
    override val name: String,
    override val mark: Mark
) : Player {
    override fun copy(mark: Mark): Player {
        return HumanPlayer(this.name, mark)
    }

}
