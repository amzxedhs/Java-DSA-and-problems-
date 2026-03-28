import java.util.Scanner;

public class PlainLCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the 2 numbers");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int min,max,lcm=0;
        if(num1<num2){
            min=num1;
            max=num2;
        }
        else{
            min=num2;
            max=num1;
        }
        while(true){
            lcm+=max;
            if ((lcm % num1 == 0) && (lcm % num2 == 0)){
                System.out.println("The LCM of "+ num1 + " and " + num2 + " is " + lcm);
                break;
            }
        }
    }
}
