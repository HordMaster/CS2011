// Sebastian Magana, Mark Familara, Brandon Paxtor, Andy Voong
// CS 2011
// Section numbers: 09 & 10
// Description: In this program, we were task with designing and implementing a
//              text-based adventure game for our Final project. The theme of our
//              adventure game we decided to do are figuring out the riddles we
//              have imported in-order to win the mystary prize. There are 4
//              doors to choose from and each one contains a riddle that the user
//              has to figure out. If the user enters the correct answer, they
//              get to play a mini game and either win the prize or they would lose.
//              If the user answer is wrong, they head back to the main room and
//              gets to try again or choose a different door.

import java.util.Scanner;
import java.util.Random;

public class Gamecode {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    if(args.length != 0 && args[0].equals("-help")) {
      displayHelp();
    }

    mainRoom();

    }

  public static void mainRoom() {
    Scanner input = new Scanner(System.in);
    //The user chooses which door they want to enter.
    System.out.println("You enter a room and you see 4 doors infront of you.");
    pause(2500);
    System.out.println("Pick a door: 🚪   🚪   🚪   🚪");
    System.out.println("~~~~~~~~~~ 1 ~~ 2 ~~ 3 ~~ 4 ~~~~~~~~~~");
    int door = input.nextInt();
    boolean attempt = true;

      //if-else statement to display which door the user has picked.

      chooseDoor(door);
    }

    public static void displayHelp() {
      System.out.println("Help");
      System.exit(0);
    }

  public static void displayDoorOne() {
    Scanner input = new Scanner(System.in);
    String wordAnwser = "ECHO";

    System.out.println("You answer this riddle correctly and you may pass!");
    pause(1500);
    System.out.println("I speak without a mouth and hear without ears."
          + " I have no body, but I come alive with wind. What am I? ");

    String response = input.nextLine();
    String checkResponse = response.toUpperCase();

    if (response.equalsIgnoreCase(wordAnwser)) {
      System.out.println("You are Correct! You may procced.");
      displayTheDice();

    } else {
      System.out.println("Wrong answer!");
      System.out.println("Heading back to the main room...");

      mainRoom();


    }
  }

  public static void displayDoorTwo() {
    Scanner input = new Scanner(System.in);
    String wordAnwser = "R";
    System.out.println("You answer this riddle correctly and you may pass!");
    pause(1500);
    System.out.println("What is seen in the middle of March and April that"
                + "can’t be seen at the beginning or end of either month?");

    String response = input.nextLine();
    String checkResponse = response.toUpperCase();

    if (response.equalsIgnoreCase(wordAnwser)) {
      System.out.println("You are Correct! You can continue");
      displayFillInTheBlank();

    } else {
      System.out.println("Wrong answer!");
      System.out.println("Heading back to the main room...");

      mainRoom();
    }
  }

  public static void displayDoorThree() {
    Scanner input = new Scanner(System.in);
    String wordAnwser = "FOOTPRINTS";
    System.out.println("You answer this riddle correctly and you may pass!");
    pause(1500);
    System.out.println("The more you take, the more you leave behind."
                      + " What are they?");

    String response = input.nextLine();
    String checkResponse = response.toUpperCase();

    if (response.equalsIgnoreCase(wordAnwser)) {
      System.out.println("You are Correct!");
      displaySpellingB();

    } else {
      System.out.println("Wrong answer!");
      System.out.println("Heading back to the main room...");

      mainRoom();
    }
  }

  public static void displayDoorFour() {
    Scanner input = new Scanner(System.in);
    String wordAnwser = "RIVER";
    System.out.println("You answer this riddle correctly and you may pass!");
    pause(1500);
    System.out.println("What can run but never walks, has a mouth but"
    + "never talks, has a head but never weeps, has a bed but never sleeps?");

    String response = input.nextLine();
    String checkResponse = response.toUpperCase();

    if (response.equalsIgnoreCase(wordAnwser)) {
      System.out.println("You are Correct!");
      displaySlotMachine();

    } else {
      System.out.println("Wrong answer!");
      System.out.println("Heading back to the main room...");

      mainRoom();
    }
  }

  public static void chooseDoor(int chosen) {

    if (chosen == 1) {
      displayDoorOne();
    }
    else if (chosen == 2) {
      displayDoorTwo();
    }
    else if (chosen == 3) {
      displayDoorThree();
    }
    else if (chosen == 4){
      displayDoorFour();
    }
  }

  public static void displayTheDice() {
  Scanner input = new Scanner(System.in);
  int infiniteDice = (int)(Math.random() * 6);
  System.out.println("Roll this dice 🎲 that has infinite possibilites. Don't be"
                      + "afraid it can result in great wealth or in DEATH");
  pause(1500);
  System.out.println("Press 'r' to roll");
  char roll = input.nextLine().charAt(0);

  if (roll == 'r') {
    System.out.println(infiniteDice);
    if (infiniteDice < 2) {
      System.out.println("Such luck!");
      pause(1500);
      System.out.println("You now have wealth!");
      pause(1500);
      System.out.println("Continue thorugh the DoorGames");
      displayFinalDoor();
    }
    else if (infiniteDice >= 2 ) {
      System.out.println("You are unlucky");
      pause(1500);
      System.out.println("You have received DEATH!");
    }
  }
  else {
    System.out.println("Take a risk and roll");
  }
}

  public static void displayFillInTheBlank() {
    Scanner input = new Scanner(System.in);
    String magicWord = "PLEASE";
    System.out.println("You may receive a gift if you anwser correctly.");
    pause(1500);
    System.out.println("Fill in the blank: May I ______ recieve my prize.");
    String blank = input.nextLine();
    if (blank.equalsIgnoreCase(magicWord)) {
      System.out.println("You are correct and you may.");
      pause(1500);
      System.out.println("Here is your prize: 👑");
      pause(1500);
      System.out.println("Continue through the DoorGames");
      displayFinalDoor();
    }
    else {
      System.out.println("Not quite");
    }
}

public static void displaySpellingB() {
  Scanner input = new Scanner(System.in);
  String wordOne = "ELEPHANT";
  String wordTwo = "CHAMELEON";
  String wordThree = "HIPPOPOTAMUS";
  System.out.println("What is the only mammals that can’t jump?");
  System.out.println("Which animal can move its eyes independently?");
  System.out.println("Which mammal is known to have the most powerful bite in the world?");
  System.out.println("Spell these 3 animals out: ");
  String anwserOne = input.nextLine();
  String anwserTwo = input.nextLine();
  String anwserThree = input.nextLine();

  if (anwserOne.equalsIgnoreCase(wordOne) && anwserTwo.equalsIgnoreCase(wordTwo) && anwserThree.equalsIgnoreCase(wordThree)) {
    System.out.println("All 3 correct!");
    pause(1500);
    System.out.println("Continue thorugh the DoorGames");
    displayFinalDoor();
  }
  else {
    System.out.println("You missed some");
  }
}

  public static void displaySlotMachine() {
    Random rand = new Random();
    Scanner input = new Scanner(System.in);

    int slotOne = rand.nextInt(5);
    int slotTwo = rand.nextInt(5);
    int slotThree = rand.nextInt(5);

    System.out.println ("Welcome! you can receive your gift if the slot" +
                        " machine gives you the money!");
    pause(1500);
    System.out.println ("Press 'r' to roll");
    char slotMachineRoll = input.nextLine().charAt(0);

    if (slotMachineRoll == 'r') {

      System.out.println(slotOne);
      System.out.println(slotTwo);
      System.out.println(slotThree);
      if (slotOne == slotTwo && slotOne == slotThree) {
        System.out.println("JACKPOT! You have won Elon Musk's credit card");
      } else if (slotTwo == slotThree || slotTwo == slotOne) {
        System.out.println("Congrats! Your prize is 500,000 diamonds.");
    } else {
      System.out.println("Sorry, better luck next time");
      }
      }
    }

    public static void displayFinalDoor() {
      Scanner input = new Scanner(System.in);
      System.out.println("This is the last door");
      pause(1500);
      System.out.println("If you get this you WIN!");
      pause(1500);
      System.out.println("How many doors did you go through?");
      System.out.println("Final Answer: ");
      String finalAnswer = "three";
      String two = input.nextLine();

        if (finalAnswer.equalsIgnoreCase(two)) {
          System.out.println("WINNER!!!!!");
          pause(1500);
          System.out.println("CONGRATULATIONS");
        }
        else {
          System.out.println("INCORRECT");
          pause(1500);
          System.out.println("YOU LOOSE");
        }

    }
    // Pause
    public static void pause(long milliseconds) {
       try {
         Thread.sleep(milliseconds);
       } catch (InterruptedException ie) {}
     }

}
