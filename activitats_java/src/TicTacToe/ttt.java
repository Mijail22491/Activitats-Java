package TicTacToe;

import multidimensionalArrays.biarr;
import java.util.Scanner;

public class ttt {

    static char[][] grid = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    static boolean playerOneTurn = true;

    static boolean gameOver = false;
    static boolean tie = false;

    static String winner = "";

    public static void main(String[] args) {

        while (gameOver == false) {
            
            Scanner scanner = new Scanner(System.in);
            
            printGrid();

            playGame(scanner);

            checkWinner(grid);

        }

        finishGame();
            
    }

    public static void finishGame() {
        printGrid();

        if (tie && winner.isBlank()) {
            System.out.println("It's a Tie! Nobody won.\n");
        }
        else {
            System.out.println(winner + " Has Won.\n");
        }
    }

    public static void playGame(Scanner scanner) {
        System.out.print(getPlayerTag() + ":\n- Enter row(1 - 3): ");
            
        int row = scanner.nextInt();

        System.out.print("- Enter column(1 - 3): ");
        int column = scanner.nextInt();

        row -= 1;
        column -= 1;

        // Checks
    
        if ((row < 0 || row >= grid.length) || (column < 0 || column >= grid[0].length)) {
                
            System.out.print("\nInvalid Row/Column.\n");
            return;
        }

        if (grid[row][column] == 'X' || grid[row][column] == 'O') {

            System.out.print("\nCell is ocuppied, try another one.\n");
            return;
        }
           // Game
            
        if (playerOneTurn) {
            updateGrid(column, row, 'X');
        }
        else {
            updateGrid(column, row, 'O');
        }

        playerOneTurn = !playerOneTurn;

    }

    public static void printGrid() {

        System.out.print("\n");
        biarr.printByRowsChar(grid);
        System.out.print("\n");

    }

    public static String getPlayerTag() {

        if (playerOneTurn) {
            return "Player 1 (X)";
        }
        else {
            return "Player 2 (O)";
        }

    }

    public static void updateGrid(int x, int y, char c) {
        grid[y][x] = c;
    }

    public static void checkWinner(char[][] grid) {

        char p1 = 'X';
        char p2 = 'O';

        if (areRowsChar(p1) || areColumnsChar(p1) || isAscendingDiagonalChar(p1) || isDescendingDiagonalChar(p1)) {
            winner = "Player 1 (X)";
            gameOver = true;
        }

        else if (areRowsChar(p2) || areColumnsChar(p2) || isAscendingDiagonalChar(p2) || isDescendingDiagonalChar(p2)) {
            winner = "Player 2 (O)";
            gameOver = true;
        }

        checkForTie(grid);

    }

    public static void checkForTie(char[][] grid) {

        tie = true;

        for (int y = 0; y < grid.length; y++) {
            for (int x = 0; x < grid.length; x++) {
                if (grid[y][x] != 'X' && grid[y][x] != 'O') {
                    tie = false;
                }
            }
        }

        if (tie) {
            tie = true;
            gameOver = true;
        }

    }

    public static boolean areRowsChar(char c) {

        boolean winner = false;

        for (int y = 0; y < grid.length; y++) {

            winner = true;

            for (int x = 0; x < grid[y].length; x++) {
                if (grid[y][x] != c) {
                    winner = false;
                }    
            }

            if (winner == true) {
                return winner;
            }
        }

        return winner;

    }

    public static boolean areColumnsChar(char c) {

        boolean winner = false;

        for (int y = 0; y < grid.length; y++) {

            winner = true;

            for (int x = 0; x < grid[y].length; x++) {
                if (grid[x][y] != c) {
                    winner = false;
                }    
            }

            if (winner == true) {
                return winner;
            }
        }

        return winner;

    }

    public static boolean isDescendingDiagonalChar(char c) {

        boolean winner = true;

            for (int y = 0; y < grid.length; y++) {
                if (grid[y][y] != c) {
                    winner = false;
                }    
            }

            return winner;

    }

    public static boolean isAscendingDiagonalChar(char c) {

        boolean winner = true;

            for (int y = 0; y < grid.length; y++) {
                if (grid[(grid.length - 1) - y][y] != c) {
                    winner = false;
                }    
            }

            return winner;
    }

}