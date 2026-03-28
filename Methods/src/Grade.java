import java.util.Scanner;

public class Grade {
    static void DisplayStudentGrade(String name , int score){
        System.out.println(name+" Got "+calculateGrade(score)+" grade");
    }
    static String calculateGrade(double score){
        if(score>=60 && score<=69){
            return "D";
        }
        else if(score>=70 && score<=79){
            return "C";
        }
        else if(score>=80 && score<=89){
            return "B" ;
        }
        else if(score>=90 && score<=99){
            return "A";
        }
        else if(score<60){
            return "F";
        }
        else{
            return "invalid score";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Name:  ");
        String name = sc.nextLine();
        System.out.println("Enter your Score: ");
        int score = sc.nextInt();
        DisplayStudentGrade(name, score);
    }
}
