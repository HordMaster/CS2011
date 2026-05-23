//Andy Voong
//Brandon Paxtor
import java.util.Scanner;

public class TypingTutor {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Type the following:");
    char ch1 = (char)('a' + (Math.random() * ('z' - 'a' + 1)));
    char ch2 = (char)('A' + (Math.random() * ('Z' - 'A' + 1)));
    char ch3 = (char)('A' + (Math.random() * ('Z' - 'A' + 1)));
    char ch4 = (char)('A' + (Math.random() * ('Z' - 'A' + 1)));
    String word = "" + ch1 + ch2 + ch3 + ch4;
    System.out.println( " " + ch1 + ch2 + ch3 + ch4);
    String ch = input.nextLine();

    if(ch.equals(word)) {
      System.out.print("You got it!");
    }
    else if(!ch.equalsIgnoreCase(word)) {
      System.out.println("wrong.");
    }
    else {
      System.out.println("Almost right, but mind the case next time.");
    }
  }
}
