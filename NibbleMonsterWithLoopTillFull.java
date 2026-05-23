import java.util.Scanner;

public class NibbleMonsterWithLoopTillFull{
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int hunger = (int)(Math.random() * 500);
    //int hunger = (int)(Math.random() * 500);

    System.out.println("Monster hungry :E");
    System.out.println("H U N G E R: " + hunger);

    while (hunger > 0) {
      //System.out.println("H U N G E R: " + hunger);
      System.out.print("Feed monster nibble :o"); //prompts user and gets input
      char nibble = input.next().charAt(0);

      if (nibble >= 'a' && nibble <= 'f') { // checks for hex char from a - f
        System.out.println("yum!");
        int food = (int)(nibble);
        System.out.println("H U N G E R: " + hunger);
        hunger -= food;
      }
      else if (nibble >= 'A' && nibble <= 'F') { // checks for char from A - F
        System.out.println("YUM!");
        int food = (int)(nibble);
        System.out.println("H U N G E R: " + hunger);
        hunger -= food;
      }
      else if (nibble >= '0' && nibble <= '9') { //Checks for char from 0 - 9
        System.out.println("mO4r fOOd!");
        int food = (int)(nibble);
        System.out.println("H U N G E R: " + hunger);
        hunger -= food;
      }
      else {
        System.out.println("Eww! :o=" + nibble); //does this incase submission meets no requirements
        int food = (int)(nibble);
        System.out.println("H U N G E R: " + hunger);
        hunger += food;
      }
    }
    System.out.println("Monster full :)");
    System.out.println("You may go");
  }
}
