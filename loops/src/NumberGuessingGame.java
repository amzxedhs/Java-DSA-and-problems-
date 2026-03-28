
import java.util.*;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Random amz = new Random();
        int num = amz.nextInt(100) + 1;
        System.out.println("WELCOME TO THE NUMBER GUESSING GAME \nYOU HAVE ONLY 10 GUESSES \nTHE RANGE IS FROM 1-100");
        Scanner in = new Scanner(System.in);
        int yournum;
        int count=0;
        String difficulty;
        do {
            System.out.println("Enter difficulty level: ");
            difficulty = in.nextLine().toLowerCase();
            count = switch (difficulty) {
                case "easy" -> 10;
                case "medium" -> 7;
                case "hard" -> 4;
                default -> {
                    System.out.println("Invalid difficulty level");
                    yield -1;
                }
            };
        }while(count==-1);
        game:do{
            System.out.println("Guess The number: ");
            yournum = in.nextInt();
            if(yournum<1 || yournum >100 ){
                System.out.println("Invalid number");
                continue;
            }
            if(yournum==num){
                System.out.println("You win the Game ");
                break game;
            }
            else if(yournum>num){
                System.out.println("Too High");
                count--;
                System.out.println("You have only "+count+" guesses remaining");
            }
            else if(yournum<num){
                System.out.println("Too Low");
                count--;
                System.out.println("You have only "+count+" guesses remaining");
            }
        }while(count!=0);
        if(count==0){
            System.out.println("You are out of attempts , YOU LOSE , The number is "+num);
        }
        System.out.println("The game is finished");
    }
}
