package com.minesweeper.model;

/**
 * Represents a single cell in the Minesweeper grid.
 * A cell can be revealed or hidden, contain a mine, or have adjacent mine counts.
 */
public class Cell {
    private boolean mine;
    private boolean revealed;
    private int adjacentMineCount;

    /**
     * Creates a new cell that is initially hidden and not a mine.
     */
    public Cell() {
        this.mine = false;
        this.revealed = false;
        this.adjacentMineCount = 0;
    }

    /**
     * Sets this cell to contain a mine.
     */
    public void setMine() {
        this.mine = true;
    }

    /**
     * Reveals this cell.
     */
    public void reveal() {
        this.revealed = true;
    }

    /**
     * Checks if this cell is revealed.
     *
     * @return true if revealed, false otherwise
     */
    public boolean isRevealed() {
        return revealed;
    }

    /**
     * Checks if this cell contains a mine.
     *
     * @return true if contains a mine, false otherwise
     */
    public boolean isMine() {
        return mine;
    }

    /**
     * Sets the count of adjacent mines.
     *
     * @param count the number of adjacent mines
     */
    public void setAdjacentMineCount(int count) {
        this.adjacentMineCount = count;
    }

    /**
     * Gets the count of adjacent mines.
     *
     * @return the number of adjacent mines
     */
    public int getAdjacentMineCount() {
        return adjacentMineCount;
    }

    /**
     * Returns the display character for this cell.
     * '_' for unrevealed, 'X' for revealed mine, digit for mine count, '0' for no adjacent mines.
     *
     * @return the display character
     */
    public String getDisplayChar() {
        if (!revealed) {
            return "_";
        }
        if (mine) {
            return "X";
        }
        return String.valueOf(adjacentMineCount);
    }

    /**
     * Checks if this cell can be safely revealed (not a mine and not already revealed).
     *
     * @return true if the cell is safe to reveal
     */
    public boolean isSafe() {
        return !mine && !revealed;
    }
}

