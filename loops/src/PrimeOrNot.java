import java.util.Scanner;

public class PrimeOrNot {
    public static void main(String[] args) {
        int count=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        for (int i=1;i<=n;i++){
            if(n%i!=0){
                count++;
            }
        }
        if((count+2) == n){
            System.out.println("The number is prime");
        }
        else{
            System.out.println("The number is composite");
        }
    }
}
