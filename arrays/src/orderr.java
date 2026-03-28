import java.util.Scanner;

public class orderr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=0;
        int sum=0;
        int[] arr = new int[10];
        System.out.println("Here are the list of items with prices (max 10 you can buy): 1) maggie - 5rs \n 2) chicken - 80 rs \n 3) egg - 5 rs \n 4) juice - 10rs");
         for(int i=0;i<10;i++){
            System.out.print("Enter the item number : ");
            n=sc.nextInt();
            switch (n) {
                case 1 ->arr[i] = 5;
                case 2 ->arr[i] = 80;
                case 3 ->arr[i] = 5;
                case 4 ->arr[i] = 10;
            }
             System.out.print("Do you want to terminate (Y/N): ");
            String ch = sc.next().toLowerCase();
            if(ch.equals("y")){
                break;
            }
            else if(ch.equals("n")){
                continue;
            }
         }
         for(int i=0;i<10;i++){
             sum = sum + arr[i];
         }
         System.out.println("Total rupees : " + sum+ "rs");



    }
}
