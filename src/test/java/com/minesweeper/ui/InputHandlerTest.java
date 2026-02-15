package com.minesweeper.ui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the InputHandler class.
 */
public class InputHandlerTest {

    @Test
    public void testGetGridSizeValidInput() {
        String input = "4\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        InputHandler handler = new InputHandler();
        int size = handler.getGridSize();

        assertEquals(4, size, "Should return the input grid size");
        handler.close();
    }

    @Test
    public void testGetGridSizeInvalidThenValid() {
        String input = "invalid\n5\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        InputHandler handler = new InputHandler();
        int size = handler.getGridSize();

        assertEquals(5, size, "Should return valid input after invalid attempt");
        handler.close();
    }

    @Test
    public void testGetMineCountValidInput() {
        String input = "3\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        InputHandler handler = new InputHandler();
        int mines = handler.getMineCount(4);

        assertEquals(3, mines, "Should return the input mine count");
        handler.close();
    }

    @Test
    public void testGetMineCountExceedsMaximum() {
        String input = "100\n2\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        InputHandler handler = new InputHandler();
        int mines = handler.getMineCount(4);

        assertEquals(2, mines, "Should reject count exceeding maximum and accept valid input");
        handler.close();
    }

    @Test
    public void testGetSquareSelectionValidInput() {
        String input = "A1\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        InputHandler handler = new InputHandler();
        int[] selection = handler.getSquareSelection(4);

        assertEquals(0, selection[0], "Row should be 0 (A)");
        assertEquals(0, selection[1], "Column should be 0 (1)");
        handler.close();
    }

    @Test
    public void testGetSquareSelectionDifferentPositions() {
        String input = "D4\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        InputHandler handler = new InputHandler();
        int[] selection = handler.getSquareSelection(4);

        assertEquals(3, selection[0], "Row should be 3 (D)");
        assertEquals(3, selection[1], "Column should be 3 (4)");
        handler.close();
    }

    @Test
    public void testGetSquareSelectionInvalidThenValid() {
        String input = "INVALID\nB2\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        InputHandler handler = new InputHandler();
        int[] selection = handler.getSquareSelection(4);

        assertEquals(1, selection[0], "Row should be 1 (B)");
        assertEquals(1, selection[1], "Column should be 1 (2)");
        handler.close();
    }

    @Test
    public void testGetSquareSelectionInvalidRow() {
        String input = "E1\nA1\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        InputHandler handler = new InputHandler();
        int[] selection = handler.getSquareSelection(4);

        assertEquals(0, selection[0], "Should reject invalid row and accept valid input");
        assertEquals(0, selection[1], "Column should be 0");
        handler.close();
    }

    @Test
    public void testGetSquareSelectionInvalidColumn() {
        String input = "A5\nA1\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        InputHandler handler = new InputHandler();
        int[] selection = handler.getSquareSelection(4);

        assertEquals(0, selection[0], "Row should be 0");
        assertEquals(0, selection[1], "Should reject invalid column and accept valid input");
        handler.close();
    }

    @Test
    public void testPlayAgain() {
        String input = "\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        InputHandler handler = new InputHandler();
        boolean result = handler.playAgain();

        assertTrue(result, "playAgain should return true");
        handler.close();
    }
}

