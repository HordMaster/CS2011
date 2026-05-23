import java.util.Scanner;

public class NibbleMonsterWithDisplayAndIsMethods {
  public static void main(String[] args) {
    // Initiliaze Scanner
    Scanner input = new Scanner(System.in);

    System.out.println("Monster Hungry :E");

    // Creates a boolean variable to be used in the
    // parameters for the while loop
    boolean isHappy = true;

    // Using a do while loop instead of while so the code can at least run once
    do {
      // Asks the user for a nibble
      System.out.print("Feed monster nibble :o ");
      char nibble = input.next().charAt(0);

      // Uses the isNibble() method to update the isHappy boolean
      isHappy = isNibble(nibble);
      displayResponse(isHappy);
    } while(isHappy);

    // Close the Scanner to end the program
    input.close();
  }

  // Method that returns true if the offering is a nibble. False, if it isn't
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

  // Display method with a boolean parameter
  public static void displayResponse(boolean isNibble) {

    System.out.println("*monster tastes your offering*");
    
    if (!isNibble) {
      // Not a nibble
      System.out.println("AAARGH WHAT DIS????\nG O  A W A Y");
    }
  }
}
