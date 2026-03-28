import java.util.Scanner;

public class PAlindrome {
    public static void main(String[] args) {
        int n;
        System.out.println("enter any number to check if the string is palindomre or not : ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int original=n;
        int temp=0,result=0;
        for (;n!=0;n=n/10){
            result = n%10;
            temp = temp*10+result;
        }
        if(temp==original){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }
}
