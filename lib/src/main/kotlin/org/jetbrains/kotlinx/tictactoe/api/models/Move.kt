package org.jetbrains.kotlinx.tictactoe.api.models

import org.jetbrains.kotlinx.tictactoe.api.board.Coordinate
import java.time.Instant

data class Move(val playerId: String, val coordinate: Coordinate, val time: Instant)