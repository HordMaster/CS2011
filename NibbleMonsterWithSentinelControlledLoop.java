import java.util.Scanner;

public class NibbleMonsterWithSentinelControlledLoop{
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    char nibble;

    System.out.println("Monster hungry :E");
    System.out.println("Enter 'q' or 'Q' when you run out of snacks");

    do {
      System.out.print("Feed monster nibble :o"); //prompts user and gets input
      nibble = input.next().charAt(0);

      if (nibble >= 'a' && nibble <= 'f') { // checks for hex char from a - f
        System.out.println("yum!");
      }
      else if (nibble >= 'A' && nibble <= 'F') { // checks for char from A - F
        System.out.println("YUM!");
      }
      else if (nibble >= '0' && nibble <= '9') { //Checks for char from 0 - 9
        System.out.println("mO4r fOOd!");
      }
      else {
        System.out.println("Eww! :o=" + nibble); //does this incase submission meets no requirements
      }
    } while (nibble != 'q' && nibble != 'Q');

    System.out.println("Bye quitter.");
  }
}
