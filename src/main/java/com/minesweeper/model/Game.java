package com.minesweeper.model;

/**
 * Represents the game state and handles game logic.
 */
public class Game {
    private Board board;
    private GameState gameState;

    /**
     * Enumeration for game states.
     */
    public enum GameState {
        PLAYING, WON, LOST
    }

    /**
     * Creates a new game with the specified board.
     *
     * @param board the game board
     */
    public Game(Board board) {
        this.board = board;
        this.gameState = GameState.PLAYING;
    }

    /**
     * Processes a player move by revealing a cell.
     *
     * @param row the row index
     * @param col the column index
     * @return the result of the move
     */
    public MoveResult makeMove(int row, int col) {
        if (gameState != GameState.PLAYING) {
            return new MoveResult(false, "Game is not in progress", gameState);
        }

        boolean hitMine = board.revealCell(row, col);

        if (hitMine) {
            gameState = GameState.LOST;
            return new MoveResult(true, "Mine", gameState);
        }

        if (board.isGameWon()) {
            gameState = GameState.WON;
            return new MoveResult(true, "Won", gameState);
        }

        int adjacentMines = board.getCell(row, col).getAdjacentMineCount();
        return new MoveResult(true, String.valueOf(adjacentMines), gameState);
    }

    /**
     * Gets the current game state.
     *
     * @return the game state
     */
    public GameState getGameState() {
        return gameState;
    }

    /**
     * Gets the board.
     *
     * @return the game board
     */
    public Board getBoard() {
        return board;
    }

    /**
     * Represents the result of a player move.
     */
    public static class MoveResult {
        private final boolean successful;
        private final String message;
        private final GameState state;

        /**
         * Creates a new move result.
         *
         * @param successful whether the move was successful
         * @param message the message (adjacent mine count, "Mine", or "Won")
         * @param state the resulting game state
         */
        public MoveResult(boolean successful, String message, GameState state) {
            this.successful = successful;
            this.message = message;
            this.state = state;
        }

        public boolean isSuccessful() {
            return successful;
        }

        public String getMessage() {
            return message;
        }

        public GameState getState() {
            return state;
        }
    }
}

