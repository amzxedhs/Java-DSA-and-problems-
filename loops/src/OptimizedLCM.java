import java.util.Scanner;

public class OptimizedLCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the two numbers");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int lcm = 0,min,max,temp;
        if(num1<num2){
            min=num1;
            max=num2;
        }
        else{
            min=num2;
            max=num1;
        }
        while(min!=0){
            temp=min;
            min=max%min;
            max=temp;
        }
        lcm=(num1*num2)/max;
        System.out.println("The LCM of " + num1 + " and " + num2 + " is " + lcm+"\n " +
                "And the GCD of " + num1 + " and " + num2 + " is " + max);
    }
}
