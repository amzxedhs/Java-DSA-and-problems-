import java.util.Scanner;

public class eligibletovote {
    static String eligibility(int age){
        if(age>18){
            return "eligible";
        }
        else{
            return "not eligible";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age: ");
        int age = sc.nextInt();
        System.out.println("You are "+eligibility(age)+" to vote");
    }
}
