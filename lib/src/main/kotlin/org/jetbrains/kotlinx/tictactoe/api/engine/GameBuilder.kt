package org.jetbrains.kotlinx.tictactoe.api.engine

import org.jetbrains.kotlinx.tictactoe.api.TicTacToe
import org.jetbrains.kotlinx.tictactoe.api.board.Board
import org.jetbrains.kotlinx.tictactoe.api.models.players.ComputerPlayer
import org.jetbrains.kotlinx.tictactoe.api.models.players.HumanPlayer
import org.jetbrains.kotlinx.tictactoe.api.models.players.Player
import org.jetbrains.kotlinx.tictactoe.api.models.strategy.AutomatedMoveStrategy
import org.jetbrains.kotlinx.tictactoe.api.models.strategy.LLMMoveStrategy
import org.jetbrains.kotlinx.tictactoe.api.models.strategy.RandomMoveStrategy
import org.jetbrains.kotlinx.tictactoe.internal.Difficulty
import org.jetbrains.kotlinx.tictactoe.internal.GameEngine

class GameBuilder() {
    private var players: List<Player> = emptyList()
    private var board: Board? = null

    fun withBoardSize(width: Int, heigh: Int): GameBuilder {
        this.board = Board(width, heigh)
        return this
    }

    fun withBoardSize(size: Int): GameBuilder {
        withBoardSize(size, size)
        return this
    }

    fun withPlayers(vararg inputPlayers: Player): GameBuilder {
        require(inputPlayers.size > 1) { "Players must be at least 2" }

        val numOfPlayers = inputPlayers.size
        val userDefinedMarks = inputPlayers.filter { it.mark.isNotBlank() }.map { it.mark }
        val availableMarks = generateAvailableMarks(numOfPlayers, userDefinedMarks)

        // Assign marks
        val playersWithMark = inputPlayers.map { player ->
            if (player.mark.isNotBlank()) player
            else {
                val nextMark = availableMarks.removeFirst()
                player.copy(mark = nextMark)
            }
        }

        require(playersWithMark.map { it.mark }.distinct().size == playersWithMark.size) {
            "All players must have unique marks"
        }

        this.players = playersWithMark
        return this
    }

    fun withHumanVsHuman(player1Name: String, player2Name: String): GameBuilder {
        require(player1Name.isNotBlank() && player2Name.isNotBlank()) { "Player name cannot be empty" }
        withPlayers(HumanPlayer(name = player1Name), HumanPlayer(name = player2Name))
        return this
    }

    fun withHumanVsComputer(playerName: String, difficulty: Difficulty): GameBuilder {
        require(playerName.isNotBlank()) { "Player name cannot be empty" }
        val moveStrategy = moveStrategyFromDifficulty(difficulty)
        withPlayers(HumanPlayer(name = playerName), ComputerPlayer(name = "Bot", moveStrategy = moveStrategy))
        return this
    }

    fun withComputerVsComputer(difficulty1: Difficulty, difficulty2: Difficulty): GameBuilder {
        val moveStrategy1 = moveStrategyFromDifficulty(difficulty1)
        val moveStrategy2 = moveStrategyFromDifficulty(difficulty2)
        withPlayers(
            ComputerPlayer(name = "Bot 1", moveStrategy = moveStrategy1),
            ComputerPlayer(name = "Bot 2", moveStrategy = moveStrategy2)
        )
        return this
    }

    fun build(): TicTacToe {
        require(players.isNotEmpty() && players.size > 2) { "Players must be at least 2" }

        val engine = GameEngine(
            board = this.board ?: Board(),
            players = players
        )

        return TicTacToe(engine)
    }

    private fun generateAvailableMarks(numOfPlayers: Int, userDefinedMarks: List<String>): MutableList<String> {
        var availableMarks = mutableListOf("X", "O")
        if (numOfPlayers in 3..26) {
            availableMarks = ('A'..'Z').map { it.toString() }.toMutableList()
        }

        // Remove user-defined marks from available
        userDefinedMarks.forEach { userDefinedMark ->
            if (userDefinedMark in availableMarks) {
                availableMarks.remove(userDefinedMark)
            }
        }

        if (numOfPlayers > availableMarks.size) {
            error("Automatic player mark assignment for 27+ players is not supported yet.")
        }

        return availableMarks
    }

    private fun moveStrategyFromDifficulty(difficulty: Difficulty): AutomatedMoveStrategy {
        val moveStrategy = when (difficulty) {
            Difficulty.EASY -> RandomMoveStrategy()
            Difficulty.HARD -> LLMMoveStrategy()
        }
        return moveStrategy
    }
}