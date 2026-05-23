import java.util.Scanner;

public class LiveBravelyAndBeatifully {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    //char seeAgain = 'y';
    boolean keepGoing = true;

    int health = 100;

    while(health > 0 /*keepGoing*/) {
      //System.out.println("I will live as bravely and beautifuly as I can.");
      int injury = (int) (Math.random() * 25);
      System.out.println("Injury: " + injury);
      health -= injury;
    }
    System.out.println("Health is " + health);


    // int sum = 0;
    //
    // while(sum < 20 /*keepGoing*/) {
    //   System.out.println("I will live as bravely and beautifuly as I can.");
    //   sum += (int) (Math.random() * 10);
    // }
    // System.out.println("sum is " + sum);
    //-------------------------------------------------
    //System.out.println("Loop done!");

    // while(keepGoing/*seeAgain != 'N' && seeAgain != 'n'*/) /*do*/ {
    //   System.out.println("I will live as bravely and beautifuly as I can.");
    //   System.out.print("Do you want to see the phrase again? (Y/N): ");
    //   seeAgain = input.next().charAt(0);
    //   keepGoing = (seeAgain != 'N' && seeAgain != 'n');
    // } /*while(seeAgain != 'N' && seeAgain != 'n');*/
    //--------------------------------------------------
    // while(keepGoing) {
    //   System.out.println("I will live as bravely and beautifuly as I can.");
    //   keepGoing = Math.random() > 0.1;
    // }
    // System.out.println("Loop done!");
    //---------------------------------------------------
    // Scanner input = new Scanner(System.in);
    // char seeAgain = 'y';
    //
    // /*while(seeAgain != 'N' && seeAgain != 'n')*/ do {
    //   System.out.println("I will live as bravely and beautifuly as I can.");
    //   System.out.print("Do you want to see the phrase again? (Y/N): ");
    //   seeAgain = input.next().charAt(0);
    // } while(seeAgain != 'N' && seeAgain != 'n');
    //---------------------------------------------------
    // int counter = 10;
    // while(counter-- > 0 /*loop cantinuation condition*/) {
    //   System.out.println("I will live as bravely and beautifuly as I can.");
    //   //counter++; // will increase counter by 1
    //   //++counter;
    // }
    System.out.println("Loop is done!");
  }
}
