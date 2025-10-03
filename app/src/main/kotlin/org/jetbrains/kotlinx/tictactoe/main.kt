package org.jetbrains.kotlinx.tictactoe

import org.jetbrains.kotlinx.tictactoe.api.TicTacToe
import org.jetbrains.kotlinx.tictactoe.api.board.AlphanumericCoordinate
import org.jetbrains.kotlinx.tictactoe.api.board.Mark
import org.jetbrains.kotlinx.tictactoe.api.engine.GameResult
import org.jetbrains.kotlinx.tictactoe.api.engine.MoveResult
import org.jetbrains.kotlinx.tictactoe.api.models.players.ComputerPlayer
import org.jetbrains.kotlinx.tictactoe.api.models.players.HumanPlayer
import org.jetbrains.kotlinx.tictactoe.api.models.strategy.RandomMoveStrategy

fun main() {
//    val game = TicTacToe.builder()
//        .withBoardSize(3, 3)
//        .withPlayers(HumanPlayer("Mirodil", Mark.X), HumanPlayer("Mirjalol", Mark.O))
//        .build()

    val game = TicTacToe.builder()
        .withBoardSize(3, 3)
        .withPlayers(HumanPlayer("Mirodil", Mark.X), ComputerPlayer("Mirjalol", Mark.O, RandomMoveStrategy()))
        .build()

    while (!game.isGameOver()) {
        println("\n" + game.toString())
        println("\nCurrent player: ${game.currentPlayer().name} (${game.currentPlayer().mark})")

        print("Enter move (e.g., A1): ")
        val input = readlnOrNull() ?: continue

        try {
            val coordinate = AlphanumericCoordinate(input[0], input[1].toString().toInt())

            when (game.makeMove(coordinate)) {
                MoveResult.Success -> println("✓ Move accepted")
                MoveResult.InvalidCoordinate -> println("✗ Invalid coordinate")
                MoveResult.CellOccupied -> println("✗ Cell already occupied")
                MoveResult.GameAlreadyFinished -> println("✗ Game is over")
            }
        } catch (e: IllegalArgumentException) {
            println("✗ Invalid format. Use A1, B2, C3, etc.")
        }
    }

    // Game over
    println("\n" + game.toString())
    when (val result = game.result()) {
        is GameResult.Winner -> println("\n🎉 ${result.player.name} wins!")
        is GameResult.Draw -> println("\n🤝 It's a draw!")
        GameResult.InProgress -> {} // Won't happen
    }
}