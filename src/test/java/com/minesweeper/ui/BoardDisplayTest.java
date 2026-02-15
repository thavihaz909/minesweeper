package com.minesweeper.ui;

import com.minesweeper.model.Board;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the BoardDisplay class.
 */
public class BoardDisplayTest {
    private BoardDisplay boardDisplay;
    private Board board;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    public void setUp() {
        boardDisplay = new BoardDisplay();
        board = new Board(3, 1);
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @Test
    public void testDisplayBoardInitialization() {
        boardDisplay.displayBoard(board);
        String output = outputStream.toString();

        assertTrue(output.contains("Here is your minefield:"),
            "Output should contain header text");
        assertTrue(output.contains("A"), "Output should contain row label A");
        assertTrue(output.contains("1"), "Output should contain column number 1");
    }

    @Test
    public void testDisplayUpdatedBoard() {
        outputStream.reset();
        boardDisplay.displayUpdatedBoard(board);
        String output = outputStream.toString();

        assertTrue(output.contains("Here is your updated minefield:"),
            "Output should contain updated header text");
    }

    @Test
    public void testBoardDisplayDimensions() {
        boardDisplay.displayBoard(board);
        String output = outputStream.toString();
        String[] lines = output.split("\n");

        // Should have header line + board rows
        int totalLines = 1 + board.getSize() + 2; // header + rows + blank lines
        assertTrue(lines.length >= board.getSize(),
            "Output should contain at least as many lines as board rows");
    }

    @Test
    public void testDisplaysCellStates() {
        // Reveal a cell first
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                if (!board.getCell(row, col).isMine()) {
                    board.revealCell(row, col);
                    break;
                }
            }
        }

        outputStream.reset();
        boardDisplay.displayBoard(board);
        String output = outputStream.toString();

        // Should contain unrevealed cells (_) and revealed cells (numbers or 0)
        assertTrue(output.contains("_") || output.contains("0") || output.contains("X"),
            "Output should display cell states");
    }

    @Test
    public void testColumnHeadersForSmallBoard() {
        Board smallBoard = new Board(2, 1);
        outputStream.reset();
        boardDisplay.displayBoard(smallBoard);
        String output = outputStream.toString();

        assertTrue(output.contains("1"), "Should show column 1");
        assertTrue(output.contains("2"), "Should show column 2");
    }

    @Test
    public void testColumnHeadersForLargeBoard() {
        Board largeBoard = new Board(5, 2);
        outputStream.reset();
        boardDisplay.displayBoard(largeBoard);
        String output = outputStream.toString();

        assertTrue(output.contains("1"), "Should show column 1");
        assertTrue(output.contains("5"), "Should show column 5");
    }

    @Test
    public void testRowLabels() {
        outputStream.reset();
        boardDisplay.displayBoard(board);
        String output = outputStream.toString();

        // For a 3x3 board, should have rows A, B, C
        assertTrue(output.contains("A"), "Should show row A");
        assertTrue(output.contains("B"), "Should show row B");
        assertTrue(output.contains("C"), "Should show row C");
    }

    @Override
    protected void finalize() throws Throwable {
        System.setOut(System.out);
        super.finalize();
    }
}

