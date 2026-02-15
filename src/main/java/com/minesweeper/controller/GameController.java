package com.minesweeper.controller;

import com.minesweeper.model.Board;
import com.minesweeper.model.Game;
import com.minesweeper.ui.BoardDisplay;
import com.minesweeper.ui.InputHandler;

/**
 * Controls the flow of the Minesweeper game.
 */
public class GameController {
    private final InputHandler inputHandler;
    private final BoardDisplay boardDisplay;

    /**
     * Creates a new game controller.
     */
    public GameController() {
        this.inputHandler = new InputHandler();
        this.boardDisplay = new BoardDisplay();
    }

    /**
     * Starts a new game session, allowing multiple games to be played in sequence.
     */
    public void startGameSession() {
        System.out.println("Welcome to Minesweeper!");

        boolean playAgain = true;
        while (playAgain) {
            playOneGame();
            playAgain = inputHandler.playAgain();
        }

        inputHandler.close();
    }

    /**
     * Plays a single game from start to finish.
     */
    private void playOneGame() {
        // Get user inputs
        int gridSize = inputHandler.getGridSize();
        int mineCount = inputHandler.getMineCount(gridSize);

        // Initialize game
        Board board = new Board(gridSize, mineCount);
        Game game = new Game(board);

        // Display initial board
        boardDisplay.displayBoard(board);

        // Game loop
        while (game.getGameState() == Game.GameState.PLAYING) {
            int[] selection = inputHandler.getSquareSelection(gridSize);
            int row = selection[0];
            int col = selection[1];

            Game.MoveResult result = game.makeMove(row, col);

            if (!result.isSuccessful()) {
                System.out.println("This square has already been revealed.");
                continue;
            }

            // Display result message
            if (result.getState() == Game.GameState.LOST) {
                System.out.println("Oh no, you detonated a mine! Game over.");
                boardDisplay.displayUpdatedBoard(board);
            } else if (result.getState() == Game.GameState.WON) {
                boardDisplay.displayUpdatedBoard(board);
                System.out.println("Congratulations, you have won the game!");
            } else {
                // Still playing
                System.out.printf("This square contains %s adjacent mines.\n", result.getMessage());
                boardDisplay.displayUpdatedBoard(board);
            }
        }
    }
}

