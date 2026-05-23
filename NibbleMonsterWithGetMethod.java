import java.util.Scanner;

public class NibbleMonsterWithGetMethod {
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

      System.out.println(getResponse(nibble));
    }

    // Close scanner
    input.close();
  }

  public static String getResponse(char offering) {
    // 48 is 0, 57 is 9, 97 is a, 102 is f, 65 is A, 70 is F
    if (48 <= offering  && offering <= 57) {
      // 0 - 9 case
      System.out.println("m04r f00d!");
      return "m04r f00d!";

    }
    else if (97 <= offering && offering <= 102) {
      // a-f case
      return "yum!";
    }
    else if (65 <= offering && offering <= 70) {
      // A-F case
      return "YUM!";
    }
    else {
      // Not a nibble
      return ("Ewww! :o=" + offering);
    }
  }
}
