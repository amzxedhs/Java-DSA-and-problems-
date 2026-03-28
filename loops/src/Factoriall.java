import java.util.Scanner;

public class Factoriall {
    public static void main(String[] args) {
        int n , result=1;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        n = sc.nextInt();
        for(int i=n;i>0;i--){
            result *=i;
        }
        System.out.printf("The factorial of " + n + " is " + result);
    }
}
