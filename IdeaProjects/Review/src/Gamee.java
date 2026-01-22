import java.util.*;
public class Gamee {
    public static int size;
    public static int[][] grid;
    public static int emptyRow;
    public static int emptyCol;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Welcome to the Game! ===");
            System.out.println("Choose the size of the board:");
            System.out.println("1. 2x2");
            System.out.println("2. 3x3");
            System.out.println("3. 4x4");
            System.out.println("4. 5x5");
            System.out.print("Choice: ");
            choice = scanner.nextInt();

            if (choice < 1 || choice > 4) {
                System.out.println("Invalid choice!");
            } else {
                size = choice + 1; //increment since the choice started from 1
                grid = new int[size][size];
                initializeGrid();
                shuffle();
                play();
            }
        } while (choice < 1 || choice > 4);
    }

    static void initializeGrid () {
        int num = 1;
        for (int x = 0; x<size; x++) {
            for (int z = 0; z<size; z++) {
                if (num < size * size) { // so it leaves an empty space
                    grid[x][z] = num++; // print numbers starting from 1 until less than the size
                }
                else {
                    grid[x][z] = 0; //the empty space will be considered as 0.
                    emptyRow = x; //equals to the last number (before the exact size)
                    emptyCol = z;
                }
            }
        }
    }

    static void shuffle () {
        Random random = new Random();
        for (int x = 0; x<100; x++) { //100 times to iterate
            int direction = random.nextInt(4); //picks a random number between 0-3
            //each number represents direction and the random function chooses random number
            //each number from 0-3 will be moved according to the moveTile method.
            switch (direction) {
                case 0:
                    moveTile('W'); //up
                    break;
                case 1:
                    moveTile('A'); //left
                    break;
                case 2:
                    moveTile('S'); //down
                    break;
                case 3:
                    moveTile('D'); //right
                    break;
            }
        }
    }

    static void play () {
        Scanner scanner = new Scanner (System.in);

        while (!isSolved()) { //loop while puzzle is not yet solved.
            displayGrid();
            System.out.println("Move (W-Up, S-Down, A-Left, D-Right): ");
            char move = scanner.next().toUpperCase().charAt(0); //takes the index 0.
            // if the user entered a word, it will only take the first letter.
            moveTile(move);
        }
        displayGrid();
        System.out.println("Congratulations, you solved the puzzle!");
    }

    static void displayGrid() {
        System.out.println("Sliding Puzzle Grid:");
        for (int x = 0; x<size; x++) {
            for (int z = 0; z<size; z++) {
                if (grid[x][z] == 0) {
                    System.out.print("    "); //instead of printing 0, it will print an empty space.
                }
                else {
                    System.out.print(grid[x][z]+ "\t"); //tab space
                }
            }
            System.out.println();
        }
    }

    static void moveTile (char direction) {
        /*
        The newRow and newCol values are 0. For example, the initial place of the
        row and col is 1. If you press the S, the row will increase.
        for row = 1 and col = 1, it will become row = 2 and col = 1.
         */
        int newRow = emptyRow;
        int newCol = emptyCol;
        switch (direction) {
            case 'W':
                newRow--; //decreases the row
                break;
            case 'A':
                newCol--;
                break;
            case 'S':
                newRow++;
                break;
            case 'D':
                newCol++;
                break;
            default:
                return;
        }

        //the if statement is to check if the value entered is valid.
        if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size) {
            grid[emptyRow][emptyCol] = grid[newRow][newCol];
            grid[newRow][newCol] = 0;
            emptyRow = newRow;
            emptyCol = newCol;
        }
    }

    static boolean isSolved () {
        int num = 1;
        for (int x = 0; x < size; x++) {
            for (int z = 0; z < size; z++) {
                if (x == size-1 && z == size-1) return grid[x][z] == 0; //the last cell must be 0
                if (grid[x][z] != num++) return false; //puzzle is not yet solved
            }
        }
        return true; //completed the puzzle
    }
}

/*
INSTRUCTION:
-Search Online Java Compiler in Google
-Click the one named GDB Java Compiler - online editor ('yung may lightning ang logo)
-Delete the content of the compiler
-Copy and Paste this code to the compiler
-Click the "Run" above to run this code
 */