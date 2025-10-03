package org.jetbrains.kotlinx.tictactoe.internal

import org.jetbrains.kotlinx.tictactoe.api.board.Mark
import org.jetbrains.kotlinx.tictactoe.api.engine.GameResult
import org.jetbrains.kotlinx.tictactoe.api.models.players.Player

internal class WinDetector(private val board: Board, private val players: List<Player>) {

    fun checkResult(): GameResult {
        val cells = board.cells
        val width = board.width
        val height = board.height
        val winLength = board.winLength

        // Helper to get Mark at x,y safely
        fun markAt(x: Int, y: Int): Mark? {
            return if (x in 0 until width && y in 0 until height) {
                cells[y * width + x]
            } else null
        }

        // Check all directions for each cell
        for (y in 0 until height) {
            for (x in 0 until width) {
                val mark = markAt(x, y) ?: continue
                val player = players[mark.ordinal]

                // Horizontal
                if ((0 until winLength).all { dx -> markAt(x + dx, y) == mark }) {
                    return GameResult.Winner(player)
                }

                // Vertical
                if ((0 until winLength).all { dy -> markAt(x, y + dy) == mark }) {
                    return GameResult.Winner(player)
                }

                // Diagonal top-left to bottom-right
                if ((0 until winLength).all { d -> markAt(x + d, y + d) == mark }) {
                    return GameResult.Winner(player)
                }

                // Diagonal top-right to bottom-left
                if ((0 until winLength).all { d -> markAt(x - d, y + d) == mark }) {
                    return GameResult.Winner(player)
                }
            }
        }

        // Check for draw (no empty cells left)
        val isDraw = board.cells.all { it != null }
        return if (isDraw) GameResult.Draw else GameResult.InProgress
    }
}
