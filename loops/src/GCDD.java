import java.util.Scanner;

public class GCDD {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter The Two Numbers");
        int num1=in.nextInt();
        int num2=in.nextInt();
        int min=0;
        int max=0;
        int temp=0;
        if(num1<num2){
            min=num1;
            max=num2;
        }
        else if(num2<num1){
            min=num2;
            max=num1;
        }
        while(min!=0){
            temp=min;
            min=max%min;
            max=temp;
        }
        System.out.println("The GCD of " + num1 + " and " + num2 + " is " + max);
    }
}
