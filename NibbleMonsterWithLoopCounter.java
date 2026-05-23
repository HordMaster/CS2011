import java.util.Scanner;

public class NibbleMonsterWithLoopCounter{
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int counter = 1;

    System.out.println("Monster hungry :E");
    System.out.println("How many snacks you got?");
    int food = input.nextInt();

    while (counter <= food) {
      System.out.print("Feed monster nibble :o"); //prompts user and gets input
      char nibble = input.next().charAt(0);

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
        System.out.println("Disgusting! 3:<"); //does this incase submission meets no requirements
      }
      counter ++;
    }
  }
}
