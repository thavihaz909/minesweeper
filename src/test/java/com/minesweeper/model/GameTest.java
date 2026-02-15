package com.minesweeper.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Game class.
 */
public class GameTest {
    private Game game;
    private Board board;

    @BeforeEach
    public void setUp() {
        board = new Board(4, 3);
        game = new Game(board);
    }

    @Test
    public void testGameInitialization() {
        assertEquals(Game.GameState.PLAYING, game.getGameState(),
            "Game should start in PLAYING state");
        assertNotNull(game.getBoard(), "Game should have a board");
    }

    @Test
    public void testMakeValidMove() {
        // Find a non-mine cell
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                if (!board.getCell(row, col).isMine()) {
                    Game.MoveResult result = game.makeMove(row, col);
                    assertTrue(result.isSuccessful(), "Valid move should be successful");
                    assertEquals(Game.GameState.PLAYING, result.getState(),
                        "Game should still be playing");
                    return;
                }
            }
        }
    }

    @Test
    public void testMineMoveEndsGame() {
        // Find a mine cell
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                if (board.getCell(row, col).isMine()) {
                    Game.MoveResult result = game.makeMove(row, col);
                    assertTrue(result.isSuccessful(), "Move on mine should be successful");
                    assertEquals(Game.GameState.LOST, result.getState(),
                        "Game should be in LOST state");
                    assertEquals("Mine", result.getMessage(), "Message should indicate mine");
                    return;
                }
            }
        }
    }

    @Test
    public void testMoveAfterGameEnds() {
        // End the game by hitting a mine
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                if (board.getCell(row, col).isMine()) {
                    game.makeMove(row, col);

                    // Try to make another move
                    Game.MoveResult result = game.makeMove(0, 0);
                    assertFalse(result.isSuccessful(), "Should not allow move after game ends");
                    return;
                }
            }
        }
    }

    @Test
    public void testAdjacentMineCountMessage() {
        // Find a non-mine cell and make a move
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                Cell cell = board.getCell(row, col);
                if (!cell.isMine()) {
                    Game.MoveResult result = game.makeMove(row, col);
                    assertTrue(result.isSuccessful(), "Move should be successful");

                    // Message should contain the adjacent mine count
                    String message = result.getMessage();
                    assertTrue(message.matches("\\d+"), "Message should be a number");
                    int count = Integer.parseInt(message);
                    assertEquals(cell.getAdjacentMineCount(), count,
                        "Message should match adjacent mine count");
                    return;
                }
            }
        }
    }

    @Test
    public void testWinGameState() {
        // This is a complex test that requires revealing all non-mine cells
        // We'll test the logic with a small board
        Board smallBoard = new Board(2, 1);
        Game smallGame = new Game(smallBoard);

        // Reveal all non-mine cells
        boolean gameWon = false;
        for (int row = 0; row < smallBoard.getSize(); row++) {
            for (int col = 0; col < smallBoard.getSize(); col++) {
                Cell cell = smallBoard.getCell(row, col);
                if (!cell.isMine() && !cell.isRevealed()) {
                    Game.MoveResult result = smallGame.makeMove(row, col);
                    if (result.getState() == Game.GameState.WON) {
                        gameWon = true;
                        assertEquals("Won", result.getMessage(), "Message should indicate win");
                    }
                }
            }
        }

        assertTrue(gameWon, "Game should be won after revealing all non-mine cells");
        assertEquals(Game.GameState.WON, smallGame.getGameState(), "Game state should be WON");
    }

    @Test
    public void testMoveResultFields() {
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                if (!board.getCell(row, col).isMine()) {
                    Game.MoveResult result = game.makeMove(row, col);

                    assertNotNull(result.getMessage(), "Message should not be null");
                    assertNotNull(result.getState(), "State should not be null");
                    assertTrue(result.isSuccessful(), "Result should be successful");
                    return;
                }
            }
        }
    }
}

