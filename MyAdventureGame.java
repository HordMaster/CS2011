import java.util.Scanner;

public class MyAdventureGame {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    //user inputs 1 or 2.
    System.out.println("You wake up only to find Zombies entering the Castle where you sleep");
    System.out.println("You two options 1. Fight the Zombies with odds against you");
    System.out.println("Or 2: Try to escape the Castle, but you most likely not make it out.");

    System.out.println("Will you choose 1 or 2?: ");
    int user = sc.nextInt();

    //if-else statement to select the two options to either fight the Zombies or
    //try and escape the castle.
        if (user < 1 || user > 2) { //if user selects number less than 1 or greater than 2, you will die.
    System.out.println("That is not an option you will die NOW!");
    System.exit(0);

      } else if (user == 1) { //if user selects 1, they are given a riddle.
    System.out.println("What time does the sun comes up?: ");
    int answer = sc.nextInt(); //this line is expecting an integer.

        if (answer == 6) { //correct answer to riddle is 6.
    System.out.println("That is correct you live for now :) ");
    System.exit(1); //exit program.

      } else { //any other number than 6 will be incorrect and will be dead.
    System.out.println("Wrong answer your DEAD");
    System.exit(2); //exit program.
        }
      } else if (user == 2) { //if user selects 2, they are given a riddle.
    System.out.println("How many doors are in the castle?: ");
    int answer = sc.nextInt(); //this line is expecting an integer.

        if (answer == 8) { //correct answer to riddle is 8.
    System.out.println("That is correct you have escaped :) ");
    System.exit(1); //exit program

      } else { //any other number than 8 will be incorrect.
    System.out.println("Wrong answer your DEAD");
    System.exit(2); //exit program
}
        }
    }
}
