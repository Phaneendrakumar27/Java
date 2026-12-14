package com.poc;


import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];

    static Scanner sc = new Scanner(System.in);

    public static void initializeBoard() {

        char position = '1';

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                board[i][j] = position++;

            }
        }
    }

    public static void displayBoard() {

        System.out.println();

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(" " + board[i][j] + " ");

                if (j < 2) {
                    System.out.print("|");
                }
            }

            System.out.println();

            if (i < 2) {
                System.out.println("---+---+---");
            }
        }

        System.out.println();
    }

    public static boolean isValidMove(int position) {

        if (position < 1 || position > 9) {
            return false;
        }

        int row = (position - 1) / 3;

        int col = (position - 1) % 3;

        return board[row][col] != 'X' &&
               board[row][col] != 'O';
    }

    public static void makeMove(int position, char player) {

        int row = (position - 1) / 3;

        int col = (position - 1) % 3;

        board[row][col] = player;
    }

    public static boolean checkWinner(char player) {

        for (int i = 0; i < 3; i++) {

            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {

                return true;
            }
        }

        for (int j = 0; j < 3; j++) {

            if (board[0][j] == player &&
                board[1][j] == player &&
                board[2][j] == player) {

                return true;
            }
        }


        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player) {

            return true;
        }

        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player) {

            return true;
        }

        return false;
    }

    public static boolean isDraw() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j] != 'X' &&
                    board[i][j] != 'O') {

                    return false;
                }
            }
        }

        return true;
    }

    public static void playGame() {

        char currentPlayer = 'X';

        boolean gameOver = false;

        initializeBoard();

        System.out.println("===== TIC TAC TOE GAME =====");

        while (!gameOver) {

            displayBoard();

            System.out.println("Player " + currentPlayer +
                               ", enter your position (1-9):");

            if (!sc.hasNextInt()) {

                System.out.println("Invalid input! Enter a number.");

                sc.next();

                continue;
            }

            int position = sc.nextInt();

            if (!isValidMove(position)) {

                System.out.println("Invalid position! Try again.");

                continue;
            }

            makeMove(position, currentPlayer);

            if (checkWinner(currentPlayer)) {

                displayBoard();

                System.out.println("Player " + currentPlayer +
                                   " wins!");

                gameOver = true;
            }

            else if (isDraw()) {

                displayBoard();

                System.out.println("Match Draw!");

                gameOver = true;
            }
            else {

                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
    }


    public static void main(String[] args) {

        String choice;

        do {

            playGame();

            System.out.println("\nDo you want to play again? (yes/no)");

            choice = sc.next();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("Thanks for playing Tic Tac Toe!");

        sc.close();
    }
}

