import java.util.Scanner;

public class NibbleMonsterWithIsMethod {
  public static void main(String[] args) {
    // Initiliaze Scanner
    Scanner input = new Scanner(System.in);

    System.out.println("Monster Hungry :E");

    // Creates a boolean variable to be used in the
    // parameters for the while loop
    boolean isHappy = true;

    // Using a do while loop instead of while so the code can at least run once
    do {
      System.out.print("Feed monster nibble :o ");
      // Read input and cast to int for comparison
      char nibble = input.next().charAt(0);

      isHappy = isNibble(nibble);
      System.out.println("*monster tastes your offering*");
    } while(isHappy);

    System.out.println("AAARGH WHAT DIS????\n G O  A W A Y");

    // Close the Scanner to end the program
    input.close();
  }

  public static boolean isNibble(char offering) {
    // 48 is 0, 57 is 9, 97 is a, 102 is f, 65 is A, 70 is F
    if ( (48 <= offering  && offering <= 57)
          || (97 <= offering && offering <= 102)
          || (65 <= offering && offering <= 70) ) {
      // 0 - 9, a - f, A - F case
      return true;
    }
    else {
      // Not a nibble
      return false;
    }
  }
}
