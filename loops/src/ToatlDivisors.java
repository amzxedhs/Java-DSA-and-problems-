import java.util.Scanner;

public class ToatlDivisors {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num1 = input.nextInt();
        int count=0;
        for(int i=1;i<=num1/2;i++){
            if(num1%i==0){
                count++;
            }
        }
        System.out.println("Number of divisors: " + count);
    }
}
