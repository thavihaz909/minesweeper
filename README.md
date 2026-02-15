# Minesweeper — README

Project summary
A compact command-line Minesweeper implementation in Java (Maven). The code separates game logic, UI, and input handling and includes unit tests.

Quick start (environment)
- Java: JDK 11 or newer
- Maven: 3.6+

Build
From the project root:
```powershell
mvn clean package
```
This compiles the code, runs tests, and produces an executable JAR under `target/`.

Run
- With Maven:
```powershell
mvn exec:java -Dexec.mainClass="com.minesweeper.MineSweeper"
```
- Or run the jar produced by the build:
```powershell
java -jar target/minesweeper-1.0.0.jar
```

Design (short)
- `Cell`: single-square state (mine, revealed, adjacent count)
- `Board`: grid, mine placement, adjacency calculation, reveal logic (including flood-fill)
- `Game`: game state and win/loss tracking
- `BoardDisplay`: prints the visible board
- `InputHandler`: parses and validates user input
- `GameController` / `MineSweeper`: orchestrate gameplay and entry point

Key assumptions
- Grid size: integer between 2 and 26 (rows labeled A..Z)
- Mine count: at least 1 and at most 35% of total cells
- Input format: `[Letter][Number]` (case-insensitive), e.g. `A1`
- CLI only; no save/load or GUI