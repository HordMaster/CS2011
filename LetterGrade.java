
import java.util.Scanner;
public class LetterGrade {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("What is your score out of 100? ");
    int score = input.nextInt();
    String letterGrade;
    if (score >= 60 && score <= 69)
      letterGrade = "D";
    else if (score >= 70 && score <= 79 && score != 69)
      letterGrade = "C";
    else if (score >= 80 && score != 79 && score <= 89)
      letterGrade = "B";
    else if (score >= 90)
      letterGrade = "A";
    else
      letterGrade = "F";
    System.out.println("Your grade is " + letterGrade);
  }
}
