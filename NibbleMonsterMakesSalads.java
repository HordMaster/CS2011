import java.util.Scanner;

public class NibbleMonsterMakesSalads {
  public static void main(String[] args) {
    Scanner input = new Scanner (System.in);

    System.out.print("How many snacks you got???: ");
    int food = input.nextInt();
    int numOfSalad = food/3;
    System.out.println("If they are all nibbles I'll make " + numOfSalad +
                                                              " salads for us");
    String saladBowl = "";
    int saladMade = 0;
    int numOfActualSalad = 0;
    for(int nibble = 0; nibble < food; nibble++) {
      System.out.print("GIMMIE >O ");
      char salad = input.next().charAt(0);
      if (salad >= 'a' && salad <= 'f') {
        System.out.println("yaaas");
        saladBowl += salad;
        saladMade += 1;
      }
      else if (salad >= 'A' && salad <= 'F') {
        System.out.println("yAAAs");
        saladBowl += salad;
        saladMade += 1;
      }
      else if (salad >= '0' && salad <= '9') {
        System.out.println("nice");
        saladBowl += salad;
        saladMade += 1;
      }
      else {
        System.out.println("EWWW! >:O=" + salad);
        System.out.println("This is not going in our salad");
      }
      if (saladMade == 3) {
        System.out.println("<3 <3 <3  S A L A D  T I M E <3 <3 <3");
        System.out.println("           " + saladBowl + "            ");
        System.out.println("<3 <3 <3 <3 <3 <3 <3 <3 <3 <3 <3 <3 <3");
        saladMade = 0;
        numOfActualSalad += 1;
        saladBowl = "";
      }
    }
    System.out.println("We made " + numOfActualSalad + " salads together!");
    System.out.println("Come back whenever you want to pay Snoop Dog "
                      + "and Martha.");
  }
}
