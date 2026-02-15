package com.minesweeper.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Cell class.
 */
public class CellTest {
    private Cell cell;

    @BeforeEach
    public void setUp() {
        cell = new Cell();
    }

    @Test
    public void testCellInitialization() {
        assertFalse(cell.isMine(), "Cell should not be a mine by default");
        assertFalse(cell.isRevealed(), "Cell should not be revealed by default");
        assertEquals(0, cell.getAdjacentMineCount(), "Adjacent mine count should be 0 by default");
    }

    @Test
    public void testSetMine() {
        cell.setMine();
        assertTrue(cell.isMine(), "Cell should be a mine after setMine()");
    }

    @Test
    public void testRevealCell() {
        cell.reveal();
        assertTrue(cell.isRevealed(), "Cell should be revealed after reveal()");
    }

    @Test
    public void testSetAdjacentMineCount() {
        cell.setAdjacentMineCount(3);
        assertEquals(3, cell.getAdjacentMineCount(), "Adjacent mine count should be 3");
    }

    @Test
    public void testGetDisplayCharUnrevealed() {
        assertEquals("_", cell.getDisplayChar(), "Unrevealed cell should display '_'");
    }

    @Test
    public void testGetDisplayCharRevealed() {
        cell.reveal();
        cell.setAdjacentMineCount(2);
        assertEquals("2", cell.getDisplayChar(), "Revealed cell with 2 adjacent mines should display '2'");
    }

    @Test
    public void testGetDisplayCharMine() {
        cell.setMine();
        cell.reveal();
        assertEquals("X", cell.getDisplayChar(), "Revealed mine should display 'X'");
    }

    @Test
    public void testGetDisplayCharZeroAdjacent() {
        cell.reveal();
        cell.setAdjacentMineCount(0);
        assertEquals("0", cell.getDisplayChar(), "Revealed cell with 0 adjacent mines should display '0'");
    }

    @Test
    public void testIsSafeUnrevealedMine() {
        cell.setMine();
        assertFalse(cell.isSafe(), "Mine should not be safe");
    }

    @Test
    public void testIsSafeRevealedCell() {
        cell.reveal();
        assertFalse(cell.isSafe(), "Revealed cell should not be safe");
    }

    @Test
    public void testIsSafeUnrevealedNonMine() {
        assertTrue(cell.isSafe(), "Unrevealed non-mine should be safe");
    }
}

