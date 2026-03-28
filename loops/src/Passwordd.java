import java.util.Scanner;

public class Passwordd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password ="Amzedhs";
        String enteredpass;
        do{
            System.out.print("Enter your password: ");
            enteredpass = sc.nextLine();
            if(!(enteredpass.equals(password))){
                System.out.println("Password does not match, try again");
            }
        }while(!(enteredpass.equals(password)));
        System.out.println("Access Granted");
    }
}
