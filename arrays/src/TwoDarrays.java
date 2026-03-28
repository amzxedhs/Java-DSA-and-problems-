import java.util.Scanner;

public class TwoDarrays {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter No of rows: ");
            int n = sc.nextInt();
            System.out.println("Enter No of columns: ");
            int m = sc.nextInt();
        System.out.println("Enter elements: ");
            int[][] arr = new int[n][m];
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    arr[i][j] = sc.nextInt();
                }
            }
            for(int[] i:arr){
                for(int j:i){
                    System.out.print(j+" ");
                }
                System.out.println();
            }
        System.out.println("The transpose of the array is: ");
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    System.out.print(arr[j][i]+ " ");
                }
                System.out.println();
            }
    }
}
