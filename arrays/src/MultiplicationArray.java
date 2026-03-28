import java.sql.SQLOutput;
import java.util.Scanner;

public class MultiplicationArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the rows of 1st matrix: ");
        int rows = sc.nextInt();
        System.out.println("Enter the columns of 1st matrix: ");
        int columns = sc.nextInt();
        int[][] matrix = new int[rows][columns];
        System.out.println("Enter the elements of 1st matrix: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the columns of 2nd Matrix: ");
        int cols = sc.nextInt();
        int[][] matrix2 =new int[columns][cols];
        System.out.println("Enter the elements of 2nd Matrix: ");
        for (int i = 0; i < columns; i++) {
            for (int j = 0; j < cols; j++) {
                matrix2[i][j]=sc.nextInt();
            }
        }
        System.out.println();
        System.out.println("The multiplication matrix is:");
        int sum;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum=0;
                for (int k = 0; k < columns; k++) {
                    sum+=matrix[i][k]*matrix2[k][j];
                }
                System.out.print(sum + " ");
            }
            System.out.println();
        }
    }
}
