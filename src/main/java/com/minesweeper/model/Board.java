package com.minesweeper.model;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
 * Represents the Minesweeper game board.
 * Manages the grid of cells, mine placement, and game logic.
 */
public class Board {
    private final int size;
    private final int mineCount;
    private final Cell[][] grid;
    private final Random random;
    private int revealedCells;

    /**
     * Creates a new board with the specified size and mine count.
     *
     * @param size the size of the square grid (e.g., 4 for 4x4)
     * @param mineCount the number of mines to place
     * @throws IllegalArgumentException if parameters are invalid
     */
    public Board(int size, int mineCount) {
        validateInputs(size, mineCount);
        this.size = size;
        this.mineCount = mineCount;
        this.grid = new Cell[size][size];
        this.random = new Random();
        this.revealedCells = 0;
        initializeGrid();
        placeMines();
        calculateAdjacentMineCounts();
    }

    /**
     * Validates that the grid size and mine count are valid.
     *
     * @param size the grid size
     * @param mineCount the mine count
     * @throws IllegalArgumentException if inputs are invalid
     */
    private void validateInputs(int size, int mineCount) {
        if (size < 2) {
            throw new IllegalArgumentException("Grid size must be at least 2");
        }
        int maxMines = (int) (size * size * 0.35);
        if (mineCount < 1 || mineCount > maxMines) {
            throw new IllegalArgumentException(
                String.format("Mine count must be between 1 and %d for a %dx%d grid",
                    maxMines, size, size));
        }
    }

    /**
     * Initializes the grid with empty cells.
     */
    private void initializeGrid() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                grid[row][col] = new Cell();
            }
        }
    }

    /**
     * Randomly places mines on the board.
     */
    private void placeMines() {
        int placedMines = 0;
        while (placedMines < mineCount) {
            int row = random.nextInt(size);
            int col = random.nextInt(size);
            if (!grid[row][col].isMine()) {
                grid[row][col].setMine();
                placedMines++;
            }
        }
    }

    /**
     * Calculates the number of adjacent mines for each non-mine cell.
     */
    private void calculateAdjacentMineCounts() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!grid[row][col].isMine()) {
                    int count = countAdjacentMines(row, col);
                    grid[row][col].setAdjacentMineCount(count);
                }
            }
        }
    }

    /**
     * Counts the number of mines adjacent to a given cell.
     *
     * @param row the row index
     * @param col the column index
     * @return the count of adjacent mines
     */
    private int countAdjacentMines(int row, int col) {
        int count = 0;
        for (int dRow = -1; dRow <= 1; dRow++) {
            for (int dCol = -1; dCol <= 1; dCol++) {
                if (dRow == 0 && dCol == 0) continue;
                int newRow = row + dRow;
                int newCol = col + dCol;
                if (isValidPosition(newRow, newCol) && grid[newRow][newCol].isMine()) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Checks if a position is within the grid boundaries.
     *
     * @param row the row index
     * @param col the column index
     * @return true if the position is valid, false otherwise
     */
    private boolean isValidPosition(int row, int col) {
        return row >= 0 && row < size && col >= 0 && col < size;
    }

    /**
     * Reveals a cell and performs flood fill if it has no adjacent mines.
     *
     * @param row the row index
     * @param col the column index
     * @return true if the cell is a mine (game over), false otherwise
     */
    public boolean revealCell(int row, int col) {
        if (!isValidPosition(row, col)) {
            return false;
        }

        Cell cell = grid[row][col];
        if (cell.isRevealed()) {
            return false;
        }

        cell.reveal();
        revealedCells++;

        if (cell.isMine()) {
            return true; // Game over
        }

        // Flood fill if no adjacent mines
        if (cell.getAdjacentMineCount() == 0) {
            floodFill(row, col);
        }

        return false;
    }

    /**
     * Performs a flood fill to reveal adjacent cells when a cell with no adjacent mines is revealed.
     *
     * @param row the row index
     * @param col the column index
     */
    private void floodFill(int row, int col) {
        for (int dRow = -1; dRow <= 1; dRow++) {
            for (int dCol = -1; dCol <= 1; dCol++) {
                if (dRow == 0 && dCol == 0) continue;
                int newRow = row + dRow;
                int newCol = col + dCol;
                if (isValidPosition(newRow, newCol) && !grid[newRow][newCol].isRevealed()) {
                    Cell adjacentCell = grid[newRow][newCol];
                    if (!adjacentCell.isMine()) {
                        adjacentCell.reveal();
                        revealedCells++;
                        if (adjacentCell.getAdjacentMineCount() == 0) {
                            floodFill(newRow, newCol);
                        }
                    }
                }
            }
        }
    }

    /**
     * Checks if the game is won (all non-mine cells are revealed).
     *
     * @return true if the game is won, false otherwise
     */
    public boolean isGameWon() {
        int totalNonMineCells = size * size - mineCount;
        return revealedCells == totalNonMineCells;
    }

    /**
     * Gets the cell at the specified position.
     *
     * @param row the row index
     * @param col the column index
     * @return the cell at the position
     */
    public Cell getCell(int row, int col) {
        if (!isValidPosition(row, col)) {
            throw new IndexOutOfBoundsException("Invalid grid position");
        }
        return grid[row][col];
    }

    /**
     * Gets the size of the board.
     *
     * @return the board size
     */
    public int getSize() {
        return size;
    }

    /**
     * Gets the number of mines on the board.
     *
     * @return the mine count
     */
    public int getMineCount() {
        return mineCount;
    }

    /**
     * Gets the number of revealed cells.
     *
     * @return the revealed cell count
     */
    public int getRevealedCells() {
        return revealedCells;
    }
}

