
import java.util.Scanner;

public class NibbleMonsterWithForLoop {
  public static void main(String[] args) {
    Scanner input = new Scanner (System.in);

    System.out.println("Monster hungry :E ");
    System.out.print("How many snacks you got? ");
    
    for (int snacks = input.nextInt(); snacks > 0; snacks--) {
      System.out.print("Feed moster nibble :o ");
      char nibble = input.next().charAt(0);
      if (nibble >= '0' && nibble <=  '9')
      System.out.println("mo4r f00d");
      else if (nibble >= 'A' && nibble <= 'F' )
      System.out.println("YUM!");
      else if (nibble >= 'a' && nibble <= 'f')
      System.out.println("yum!");
      else
      System.out.println("Ewww! :o=" + nibble);
    }
  }
}
