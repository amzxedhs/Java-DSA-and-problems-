import java.util.*;
public class PrimeOrNot {
    static void primee(int num){
        if (num<0){
            System.out.println("You have to enter a positive number");
            return;
        }
        for(int i=2;i<Math.sqrt(num);i++){
            if(num%i==0){
                System.out.println(num+" is not a prime number");
                return;
            }
        }
        System.out.println(num+" is a prime number");
    }

    public static void main(String[] args) {
        int num;
        do {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter any number");
            num = sc.nextInt();
            primee(num);
        }while(num<0);
    }
}
