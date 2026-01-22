import java.util.Scanner;
public class CornerValue {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.print("Enter the row: ");
        int row = scanner.nextInt();
        System.out.print("Enter the column: ");
        int col = scanner.nextInt();

        int num[][] = new int[row][col];

        System.out.println("Inputs: ");
        for (int r=0; r<row; r++) {
            for (int c=0; c<col; c++) {
                num[r][c]=scanner.nextInt();
            }
        }

        System.out.println("\nElements: ");
        for (int r=0; r<row; r++) {
            for (int c=0; c<col; c++) {
                System.out.print(num[r][c]+" ");
            }
            System.out.println();
        }

        int sum = 0;
        sum=num[0][0]+num[0][col-1]+num[row-1][0]+num[row-1][col-1];
        System.out.println("\nSum of corners: " + sum);
    }
}