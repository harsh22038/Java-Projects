package com.dsainjavademo;

public class SudokuSolver {

    private static final int SIZE = 9;

    public static void main(String[] args) {
        int[][] board = {
        		{0, 0, 5, 0, 0, 9, 0, 0, 0},
        		{0, 0, 0, 0, 0, 7, 0, 0, 0},
        		{0, 0, 0, 3, 0, 0, 0, 0, 0},
        		{0, 0, 0, 0, 0, 0, 0, 0, 0}, 
        		{0, 0, 0, 0, 0, 0, 0, 0, 0},
        		{0, 0, 0, 0, 0, 0, 0, 0, 0},
        		{0, 0, 0, 0, 0, 0, 0, 0, 0},
        		{0, 0, 0, 0, 0, 0, 0, 0, 0},
        		{0, 0, 0, 0, 0, 0, 0, 0, 0}
        };

        if (solveSudoku(board)) {
            System.out.println("Solved Sudoku:");
            printBoard(board);
        } else {
            System.out.println("No solution exists.");
        }
    }

    public static boolean solveSudoku(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == 0) { // Empty cell
                    for (int num = 1; num <= 9; num++) {
                        if (isValid(board, row, col, num)) {
                            board[row][col] = num;
                            if (solveSudoku(board)) {
                                return true;
                            }
                            board[row][col] = 0; // Backtrack
                        }
                    }
                    return false; // No valid number found
                }
            }
        }
       return true;
    }
    
    public static boolean isValid(int[][] board, int row, int col, int num) {
        // Check row
        for (int i = 0; i < SIZE; i++) {
            if (board[row][i] == num) return false;
        }

        // Check column
        for (int i = 0; i < SIZE; i++) {
            if (board[i][col] == num) return false;
        }

        // Check 3x3 box
        int boxRowStart = row - row % 3;
        int boxColStart = col - col % 3;
        for (int i = boxRowStart; i < boxRowStart + 3; i++) {
            for (int j = boxColStart; j < boxColStart + 3; j++) {
                if (board[i][j] == num) return false;
            }
        }

        return true;
    }

    public static void printBoard(int[][] board) {
        for (int r = 0; r < SIZE; r++) {
            for (int d = 0; d < SIZE; d++) {
                System.out.print(board[r][d] + " ");
            }
            System.out.println();
        }
    }
}

