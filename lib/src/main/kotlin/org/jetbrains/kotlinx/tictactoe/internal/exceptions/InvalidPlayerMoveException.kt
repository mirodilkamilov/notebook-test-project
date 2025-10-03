package org.jetbrains.kotlinx.tictactoe.internal.exceptions

/**
 * Exception thrown when an invalid action is performed in the Tic-Tac-Toe game.
 * For example, attempting a human move while the current player is a computer.
 */
class InvalidPlayerMoveException(message: String) : RuntimeException(message)
