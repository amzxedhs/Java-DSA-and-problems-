import java.util.Scanner;

public class MaxArrayElements {
    public static void main(String[] args) {
        int n;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements you want in the array: ");
        n =sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements: ");
       for(int i=0;i<n;i++){
           arr[i]=sc.nextInt();
       }
        System.out.println("Your array is");
       for(int i=0;i<n;i++){
           System.out.print(arr[i] + " ");
       }
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        int min=arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("\nthe max value is " + max + "\nthe min value is " + min);
    }
}
