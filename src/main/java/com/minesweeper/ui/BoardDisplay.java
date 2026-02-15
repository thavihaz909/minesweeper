package com.minesweeper.ui;

import com.minesweeper.model.Board;
import com.minesweeper.model.Cell;

/**
 * Handles the display of the Minesweeper game board.
 */
public class BoardDisplay {

    /**
     * Displays the game board to the console.
     *
     * @param board the game board to display
     */
    public void displayBoard(Board board) {
        System.out.println("\nHere is your minefield:");
        printColumnHeaders(board.getSize());
        printBoardRows(board);
        System.out.println();
    }

    /**
     * Displays the updated game board after a move.
     *
     * @param board the game board to display
     */
    public void displayUpdatedBoard(Board board) {
        System.out.println("\nHere is your updated minefield:");
        printColumnHeaders(board.getSize());
        printBoardRows(board);
        System.out.println();
    }

    /**
     * Prints the column headers (1, 2, 3, ...).
     *
     * @param size the number of columns
     */
    private void printColumnHeaders(int size) {
        System.out.print("  ");
        for (int col = 1; col <= size; col++) {
            System.out.print(col + " ");
        }
        System.out.println();
    }

    /**
     * Prints all rows of the board.
     *
     * @param board the game board
     */
    private void printBoardRows(Board board) {
        for (int row = 0; row < board.getSize(); row++) {
            printRow(board, row);
        }
    }

    /**
     * Prints a single row of the board.
     *
     * @param board the game board
     * @param rowIndex the row index
     */
    private void printRow(Board board, int rowIndex) {
        System.out.print((char) ('A' + rowIndex) + " ");
        for (int col = 0; col < board.getSize(); col++) {
            Cell cell = board.getCell(rowIndex, col);
            System.out.print(cell.getDisplayChar() + " ");
        }
        System.out.println();
    }
}

