import java.util.Scanner;

public class CountRows {
    static void DisplayMatrix(int[][] matrix) {
        int count;
        for (int i = 0; i < matrix.length; i++) {
            count=0;
            System.out.print("The elements in the row "+ (i+1)+ " are: ");
            for (int j = 0; j < matrix[i].length; j++) {
                count++;
            }
            System.out.println(count);
        }
    }
    public static void main(String[] args) {
        int[][] matrix = {{1,2},{1,2,3,4},{1,2,3,4,5,6}};
        DisplayMatrix(matrix);

    }
}
