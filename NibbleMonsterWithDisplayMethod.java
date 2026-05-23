import java.util.Scanner;

public class NibbleMonsterWithDisplayMethod {
  public static void main(String[] args) {
    // Open scanner
    Scanner input = new Scanner(System.in);

    // Asks the user how many snacks they
    // have (how many times to run the for loop)
    System.out.println("Monster Hungry :E");
    System.out.print("How many snacks you got? ");
    int numSnacks = input.nextInt();

    // For loop that runs from 0 up to but not including the numSnacks
    for (int i = 0; i < numSnacks; i++) {
      System.out.print("Feed monster nibble :o ");
      // Read input and cast to int for comparison
      char nibble = input.next().charAt(0);

      displayMessage(nibble);
    }

    // Close scanner
    input.close();
  }

  public static void displayMessage(char nibble) {
    // 48 is 0, 57 is 9, 97 is a, 102 is f, 65 is A, 70 is F
    if (48 <= nibble  && nibble <= 57) {
      // 0 - 9 case
      System.out.println("m04r f00d!");
    }
    else if (97 <= nibble && nibble <= 102) {
      // a-f case
      System.out.println("yum!");
    }
    else if (65 <= nibble && nibble <= 70) {
      // A-F case
      System.out.println("YUM!");
    }
    else {
      // Not a nibble
      System.out.println("Ewww! :o=" + nibble);
    }
  }
}
