package com.minesweeper.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Board class.
 */
public class BoardTest {
    private Board board;

    @BeforeEach
    public void setUp() {
        board = new Board(4, 3);
    }

    @Test
    public void testBoardInitialization() {
        assertEquals(4, board.getSize(), "Board size should be 4");
        assertEquals(3, board.getMineCount(), "Board should have 3 mines");
    }

    @Test
    public void testMinesPlaced() {
        int mineCount = 0;
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                if (board.getCell(row, col).isMine()) {
                    mineCount++;
                }
            }
        }
        assertEquals(3, mineCount, "Board should have exactly 3 mines");
    }

    @Test
    public void testInvalidBoardSize() {
        assertThrows(IllegalArgumentException.class, () -> new Board(1, 1),
            "Board size must be at least 2");
    }

    @Test
    public void testInvalidMineCount() {
        assertThrows(IllegalArgumentException.class, () -> new Board(4, 0),
            "Mine count must be at least 1");
    }

    @Test
    public void testTooManyMines() {
        int maxMines = (int) (4 * 4 * 0.35); // 4 mines max for 4x4
        assertThrows(IllegalArgumentException.class, () -> new Board(4, maxMines + 1),
            "Mine count should not exceed 35% of total cells");
    }

    @Test
    public void testRevealCell() {
        // Find a non-mine cell
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                Cell cell = board.getCell(row, col);
                if (!cell.isMine()) {
                    boolean hitMine = board.revealCell(row, col);
                    assertFalse(hitMine, "Should not hit mine on non-mine cell");
                    assertTrue(cell.isRevealed(), "Cell should be revealed");
                    return;
                }
            }
        }
    }

    @Test
    public void testRevealMine() {
        // Find a mine cell
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                Cell cell = board.getCell(row, col);
                if (cell.isMine()) {
                    boolean hitMine = board.revealCell(row, col);
                    assertTrue(hitMine, "Should hit mine on mine cell");
                    assertTrue(cell.isRevealed(), "Mine cell should be revealed");
                    return;
                }
            }
        }
    }

    @Test
    public void testAdjacentMineCountCalculation() {
        // Verify that non-mine cells have correct adjacent mine counts
        int mineCellsFound = 0;
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                Cell cell = board.getCell(row, col);
                if (!cell.isMine()) {
                    int count = cell.getAdjacentMineCount();
                    assertTrue(count >= 0 && count <= 8, "Adjacent mine count should be between 0 and 8");
                }
                if (cell.isMine()) {
                    mineCellsFound++;
                }
            }
        }
        assertEquals(3, mineCellsFound, "Should find exactly 3 mines");
    }

    @Test
    public void testGameNotWonInitially() {
        assertFalse(board.isGameWon(), "Game should not be won on initialization");
    }

    @Test
    public void testRevealedCellsCount() {
        assertEquals(0, board.getRevealedCells(), "Initially no cells should be revealed");

        // Find a non-mine cell and reveal it
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                Cell cell = board.getCell(row, col);
                if (!cell.isMine()) {
                    board.revealCell(row, col);
                    assertTrue(board.getRevealedCells() > 0, "Revealed cells count should increase");
                    return;
                }
            }
        }
    }

    @Test
    public void testFloodFillWithZeroAdjacentMines() {
        // Create a small board for testing
        Board testBoard = new Board(3, 1);

        // Find a cell with 0 adjacent mines and reveal it
        for (int row = 0; row < testBoard.getSize(); row++) {
            for (int col = 0; col < testBoard.getSize(); col++) {
                Cell cell = testBoard.getCell(row, col);
                if (!cell.isMine() && cell.getAdjacentMineCount() == 0) {
                    testBoard.revealCell(row, col);
                    // Flood fill should have revealed adjacent cells
                    assertTrue(testBoard.getRevealedCells() > 1,
                        "Flood fill should reveal multiple cells");
                    return;
                }
            }
        }
    }

    @Test
    public void testInvalidCellAccess() {
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(-1, 0),
            "Should throw exception for invalid row");
        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(0, 4),
            "Should throw exception for invalid column");
    }

    @Test
    public void testRevealInvalidPosition() {
        boolean hitMine = board.revealCell(-1, 0);
        assertFalse(hitMine, "Revealing invalid position should return false");
    }

    @Test
    public void testRevealAlreadyRevealedCell() {
        // Find and reveal a non-mine cell
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                Cell cell = board.getCell(row, col);
                if (!cell.isMine()) {
                    int initialRevealed = board.getRevealedCells();
                    board.revealCell(row, col);
                    int afterFirstReveal = board.getRevealedCells();

                    // Try to reveal again
                    board.revealCell(row, col);
                    int afterSecondReveal = board.getRevealedCells();

                    // Count should not increase on second reveal
                    assertEquals(afterFirstReveal, afterSecondReveal,
                        "Revealing already revealed cell should not increase count");
                    return;
                }
            }
        }
    }
}

