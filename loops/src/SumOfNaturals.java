import java.util.Scanner;

public class SumOfNaturals {
    public static void main (String[] args){
        int n,result=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Nth number : ");
        n=sc.nextInt();
        for(int i=0 ; i<=n;i++){
            result += i;
        }
        System.out.println("The sum of the Nth natural numbers is : "+result);
    }
}
