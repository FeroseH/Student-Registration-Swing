import java.util.*;
public class Game2 {
    public static void main(String[] args) {
    initalizeBoard();
    bombLocation();
    playGame();
    }

    public static int size = 5;
    public static int bombs = 5;
    public static char[][] board = new char [size][size];
    public static boolean[][] reveal = new boolean[size][size];

    static void initalizeBoard () {
        for (int x=0; x<size; x++) {
            for (int z=0; z<size; z++) {
                board[x][z] = '_';
                reveal[x][z] = false;
            }
        }
    }

    static void bombLocation () {
        Random random = new Random();
        int bombPlace = 0;
        for (bombPlace = 0; bombPlace<bombs; bombPlace++) {
            int row = random.nextInt(size);
            int col = random.nextInt(size);
            if (board[row][col] != 'B') {
                board[row][col] = 'B';
            }
        }
    }

    static void playGame() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            displayBoard();
            System.out.print("Enter row (1-5): ");
            int row = scanner.nextInt()-1;
            System.out.print("Enter column (1-5): ");
            int col = scanner.nextInt()-1;

            if (row < 0 || row >= size || col < 0 || col >= size) {
                System.out.println("Invalid input! Try again.");
                continue;
            }

            if (board[row][col] == 'B') {
                System.out.println("\nBoom! Game Over.");
                revealBombs(); //show bombs after losing
                break;
            }
            else {
                board[row][col] = (char) ('0' + countNearbyBombs(row, col));
                reveal[row][col] = true;
            }

            if (isWin()) {
                System.out.println("You won!");
                break;
            }
        }
    }

    static void revealBombs() {
        for (int x = 0; x < size; x++) {
            for (int z = 0; z < size; z++) {
                if (board[x][z] == 'B') {
                    reveal[x][z] = true;
                }
            }
        }
        displayBoard();
    }

    static boolean isWin() {
        for (int x = 0; x < size; x++) {
            for (int z = 0; z < size; z++) {
                if (board[x][z] != 'B' && !reveal[x][z]) {
                    return false;
                }
            }
        }
        return true;
    }

    static void displayBoard() {
        System.out.println("\nBoard:");
        for (int x = 0; x < size; x++) {
            for (int z = 0; z < size; z++) {
                if (reveal[x][z]) {
                    System.out.print(board[x][z] + " ");
                } else {
                    System.out.print("_ "); // Hide bombs
                }
            }
            System.out.println();
        }
    }

    static int countNearbyBombs(int row, int col) {
        int count = 0;
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                int r = row + x;
                int c = col + z;
                if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == 'B') {
                    count++;
                }
            }
        }
        return count;
    }
}
