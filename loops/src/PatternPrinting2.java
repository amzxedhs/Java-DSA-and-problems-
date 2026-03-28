import java.util.Scanner;
public class PatternPrinting2 {
        public static void main(String[] args) {
            System.out.println("WELCOME TO THE PATTERN PRINTING");
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter no of rows: ");
            int n = sc.nextInt();
            for (int i = n; i >= 1; i--) {
                for (int j = 1; j <= i; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }

