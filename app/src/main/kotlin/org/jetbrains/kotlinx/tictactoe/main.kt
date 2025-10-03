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
//        .withPlayers(HumanPlayer("Mirodil", Mark.X), HumanPlayer("My brother", Mark.O))
//        .build()

    val game = TicTacToe.builder()
        .withBoardSize(3, 3)
        .withPlayers(HumanPlayer("Mirodil", Mark.X), ComputerPlayer("Bot", Mark.O, RandomMoveStrategy()))
        .build()

    while (!game.isGameOver()) {
        println("\n" + game.toString())
        println("\nCurrent player: ${game.currentPlayer().name} (${game.currentPlayer().mark})")

        print("Enter move (e.g., A1): ")
        val input = readlnOrNull()?.trim()?.uppercase() ?: continue

        try {
            // Regex: letter + one or more digits
            val match = Regex("""^([A-Z])(\d+)$""").matchEntire(input)
                ?: throw IllegalArgumentException("✗ Invalid format. Use e.g., A1, B3, C10.")

            val (letter, number) = match.destructured
            val coordinate = AlphanumericCoordinate(letter[0], number.toInt())

            when (game.makeMove(coordinate)) {
                MoveResult.Success -> println("✓ Move accepted")
                MoveResult.InvalidCoordinate -> println("✗ Invalid coordinate")
                MoveResult.CellOccupied -> println("✗ Cell already occupied")
                MoveResult.GameAlreadyFinished -> println("✗ Game is over")
            }
        } catch (e: IllegalArgumentException) {
            println(e.message)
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