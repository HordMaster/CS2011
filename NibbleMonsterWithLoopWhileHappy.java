import java.util.Scanner;

public class NibbleMonsterWithLoopWhileHappy {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    boolean hunger = true;

    System.out.println("Monster hungry :E");

    while (hunger) {
      System.out.print("Feed monster nibble :o"); //prompts user and gets input
      char nibble = input.next().charAt(0);

      if (nibble >= 'a' && nibble <= 'f') { // checks for hex char from a - f
        System.out.println("yum!");
        int food = (int)(nibble);
      }
      else if (nibble >= 'A' && nibble <= 'F') { // checks for char from A - F
        System.out.println("YUM!");
        int food = (int)(nibble);
      }
      else if (nibble >= '0' && nibble <= '9') { //Checks for char from 0 - 9
        System.out.println("mO4r fOOd!");
        int food = (int)(nibble);
      }
      else {
        System.out.println("Eww! :o=" + nibble); //does this incase submission meets no requirements
        int food = (int)(nibble);
        System.out.println("You tried to poison me.");
        System.out.println("Go away!");
        System.exit(1);
      }
    }
  }
}
