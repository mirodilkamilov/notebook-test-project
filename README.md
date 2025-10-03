# Test Project for Notebook Team Interns - Tic-Tac-Toe Library

A flexible Tic-Tac-Toe library that separates game logic from UI implementation.

## Features

- Human and computer players with pluggable AI strategies
- Multiple coordinate systems (alphanumeric and numeric)
- Configurable board sizes
- Type-safe move validation
- Easy to extend with custom player types and strategies

## Quick Start

```kotlin
val game = TicTacToe.builder()
    .withBoardSize(3, 3)
    .withPlayers(
        HumanPlayer("Alice", Mark.X),
        ComputerPlayer("Bot", Mark.O, RandomMoveStrategy())
    )
    .build()

game.makeMove(AlphanumericCoordinate('A', 1))
println(game)
```

## Project Structure

- `lib/` - Core library with game engine and API
- `app/` - CLI implementation example
- `notebooks/` - Kotlin Notebook demo

## Building

```bash
./gradlew build
```

## Running the CLI Game

```bash
./gradlew :app:run
```

## Testing

```bash
./gradlew test
```

## Demo Notebook

See [nootebook](notebooks/TicTacToe-Demo.ipynb) for interactive examples of using the library.
