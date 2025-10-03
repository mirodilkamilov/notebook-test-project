package org.jetbrains.kotlinx.tictactoe.api.models

import org.jetbrains.kotlinx.tictactoe.api.board.Coordinate
import org.jetbrains.kotlinx.tictactoe.api.models.players.Player
import java.time.Instant

data class Move(val player: Player, val coordinate: Coordinate, val time: Instant = Instant.now())