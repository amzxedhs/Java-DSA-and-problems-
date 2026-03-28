import java.util.Scanner;

public class calculatePrice {
    static void Calcprice(int quantity , double price , boolean ismember){
        double total=quantity*price;
        double discount;
        if(ismember){
            discount = total - 0.15*total;
            System.out.println("discount validated...\nYour total price is $"+discount);
            return;
        }
        else{
        System.out.println("Discount not validated...\nYour total price is $"+total);}
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter quantity: ");
        int quantity = sc.nextInt();
        System.out.println("Enter price: ");
        double price = sc.nextDouble();
        System.out.println("Are you a member already?: ");
        boolean member = sc.nextBoolean();
        Calcprice(quantity, price, member);
    }
}
