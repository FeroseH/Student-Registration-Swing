import java.util.Random;
import java.util.Scanner;

public class Game {
    private static final int SIZE = 5;
    private static final int BOMBS = 5;
    private static char[][] board = new char[SIZE][SIZE];
    private static boolean[][] revealed = new boolean[SIZE][SIZE];

    public static void main(String[] args) {
        initializeBoard();
        placeBombs();
        playGame();
    }

    private static void initializeBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = '_'; // Hidden tiles
                revealed[i][j] = false;
            }
        }
    }

    private static void placeBombs() {
        Random rand = new Random();
        int bombsPlaced = 0;
        while (bombsPlaced < BOMBS) {
            int row = rand.nextInt(SIZE);
            int col = rand.nextInt(SIZE);
            if (board[row][col] != 'B') {
                board[row][col] = 'B';
                bombsPlaced++;
            }
        }
    }

    private static void playGame() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            displayBoard();
            System.out.print("Enter row (0-4): ");
            int row = scanner.nextInt()-1;
            System.out.print("Enter column (0-4): ");
            int col = scanner.nextInt()-1;

            if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
                System.out.println("Invalid input! Try again.");
                continue;
            }

            if (board[row][col] == 'B') {
                System.out.println("💣 Boom! Game Over.");
                revealBombs(); // Show bombs only after losing
                break;
            } else {
                board[row][col] = (char) ('0' + countNearbyBombs(row, col));
                revealed[row][col] = true;
            }

            if (isWin()) {
                System.out.println("🎉 You won!");
                break;
            }
        }
        scanner.close();
    }

    private static void displayBoard() {
        System.out.println("\nMinesweeper Grid:");
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (revealed[i][j]) {
                    System.out.print(board[i][j] + " ");
                } else {
                    System.out.print("_ "); // Hide bombs & unclicked cells
                }
            }
            System.out.println();
        }
    }

    private static int countNearbyBombs(int row, int col) {
        int count = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int r = row + i, c = col + j;
                if (r >= 0 && r < SIZE && c >= 0 && c < SIZE && board[r][c] == 'B') {
                    count++;
                }
            }
        }
        return count;
    }

    private static boolean isWin() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] != 'B' && !revealed[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    private static void revealBombs() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == 'B') {
                    revealed[i][j] = true;
                }
            }
        }
        displayBoard();
    }
}