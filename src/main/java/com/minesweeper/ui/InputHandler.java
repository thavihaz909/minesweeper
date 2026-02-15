package com.minesweeper.ui;

import java.util.Scanner;

/**
 * Handles user input for the Minesweeper game.
 */
public class InputHandler {
    private final Scanner scanner;

    /**
     * Creates a new input handler.
     */
    public InputHandler() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Prompts the user for the grid size.
     *
     * @return the grid size
     */
    public int getGridSize() {
        System.out.print("Enter the size of the grid (e.g. 4 for a 4x4 grid): \n");
        return getPositiveInteger();
    }

    /**
     * Prompts the user for the number of mines.
     *
     * @param gridSize the size of the grid (for calculating max mines)
     * @return the number of mines
     */
    public int getMineCount(int gridSize) {
        int maxMines = (int) (gridSize * gridSize * 0.35);
        System.out.print("Enter the number of mines to place on the grid (maximum is 35% of the total squares): \n");

        while (true) {
            int mines = getPositiveInteger();
            if (mines > maxMines) {
                System.out.printf("Maximum mines for a %dx%d grid is %d. Please enter a valid number.\n",
                    gridSize, gridSize, maxMines);
                continue;
            }
            return mines;
        }
    }

    /**
     * Prompts the user to select a square to reveal.
     *
     * @param gridSize the size of the grid (for validation)
     * @return an array containing [row, col]
     */
    public int[] getSquareSelection(int gridSize) {
        System.out.print("Select a square to reveal (e.g. A1): ");

        while (true) {
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.length() < 2) {
                System.out.print("Invalid input. Please enter a square (e.g. A1): ");
                continue;
            }

            char rowChar = input.charAt(0);
            String colStr = input.substring(1);

            if (rowChar < 'A' || rowChar >= 'A' + gridSize) {
                System.out.printf("Invalid row. Please use A-%c: ", 'A' + gridSize - 1);
                continue;
            }

            try {
                int col = Integer.parseInt(colStr);
                if (col < 1 || col > gridSize) {
                    System.out.printf("Invalid column. Please use 1-%d: ", gridSize);
                    continue;
                }

                int row = rowChar - 'A';
                int gridCol = col - 1;
                return new int[]{row, gridCol};
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a square (e.g. A1): ");
            }
        }
    }

    /**
     * Prompts the user if they want to play again.
     *
     * @return true if the user wants to play again, false otherwise
     */
    public boolean playAgain() {
        System.out.print("Press any key to play again...");
        scanner.nextLine();
        return true;
    }

    /**
     * Reads a positive integer from the user input.
     *
     * @return the positive integer entered by the user
     */
    private int getPositiveInteger() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int value = Integer.parseInt(input);
                if (value <= 0) {
                    System.out.print("Please enter a positive number: ");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a positive number: ");
            }
        }
    }

    /**
     * Closes the scanner.
     */
    public void close() {
        scanner.close();
    }
}

