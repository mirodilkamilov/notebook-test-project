package org.jetbrains.kotlinx.tictactoe.api.models

import org.jetbrains.kotlinx.tictactoe.api.board.Coordinate
import org.jetbrains.kotlinx.tictactoe.api.models.players.Player
import java.time.Instant

/**
 * Represents a single move in the game.
 *
 * @param player the player who made the move
 * @param coordinate the position of the move
 * @param time the time when the move was made (defaults to now)
 */
data class Move(
    val player: Player,
    val coordinate: Coordinate,
    val time: Instant = Instant.now()
)