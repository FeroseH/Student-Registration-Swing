import java.util.*;
public class ClaimTheSpot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        char area[][] = {
            {'x', 'o', 'x', 'o'},
            {'o', 'x', 'x', 'o'},
            {'o', 'o', 'o', 'x'},
            {'x', 'x', 'o', 'x'}
        };

        while (checkO(area)) {
            System.out.println("\nChoose a spot to claim:");
            printMatrix(area);

            int row=0;
            int col=0;
            do {
                System.out.print("\nEnter row: ");
                row = scanner.nextInt()-1;
                System.out.print("Enter column: ");
                col = scanner.nextInt()-1;

                if (row<0 || row>=4 || col<0 || col>=4) {
                    System.out.println("Invalid! Enter a valid row and column.");
                }
            } while (row<0 || row>=4 || col<0 || col>=4);

            if (area[row][col] == 'o') {
                area[row][col] = 'x';
                System.out.println("\nSpot claimed successfully!");
            }
            else {
                System.out.println("\nSpot is taken!");
            }
        }
        System.out.println("\nAll spots are claimed!");
    }

    static boolean checkO (char[][] area) {
        for (int r=0; r<area.length; r++) {
            for (int c=0; c<area[r].length; c++) {
                if (area[r][c] == 'o') {
                    return true;
                }
            }
        }
        return false;
    }

    static void printMatrix(char[][] area) {
        for (int r=0; r<area.length; r++) {
            for (int c=0; c<area[r].length; c++) {
                    System.out.print(area[r][c] + " ");
                }
            System.out.println();
        }
    }
}
