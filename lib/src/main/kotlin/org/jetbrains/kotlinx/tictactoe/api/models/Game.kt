package org.jetbrains.kotlinx.tictactoe.api.models

import org.jetbrains.kotlinx.tictactoe.api.board.Board
import org.jetbrains.kotlinx.tictactoe.api.models.players.Player
import org.jetbrains.kotlinx.tictactoe.internal.GameState
import java.time.Instant
import java.util.*

data class Game(
    val id: UUID = UUID.randomUUID(),
    val board: Board,
    var players: List<Player>,
    var moves: List<Player>,
    val gameState: GameState,
    val startedAt: Instant = Instant.now(),
    var finishedAt: Instant?
)