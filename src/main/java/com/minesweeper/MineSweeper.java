package com.minesweeper;

import com.minesweeper.controller.GameController;

/**
 * Main entry point for the Minesweeper game application.
 */
public class MineSweeper {
    public static void main(String[] args) {
        GameController controller = new GameController();
        controller.startGameSession();
    }
}

