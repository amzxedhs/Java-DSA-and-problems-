import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        int digit=0, reverse=0;
        for(;n!=0;n=n/10){
            digit = n%10;
            reverse=reverse*10+digit;
        }
        System.out.println("The reversed number is : "+reverse);
    }
}
