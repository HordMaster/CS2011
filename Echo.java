import java.util.Scanner;

public class Echo {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Please type one or more words: ");
    String shout = input.nextLine();
    System.out.println("what do you want to shout???");
     if (theLine < equsls(3)) {
       System.out.println("please enter a string longer than 3");
    }
    else if(!Character.isLetter(shout.charAt(shout.length() -3))
    || !Character.isLetter(shout.charAt(shout.length() -2))
    || !Character.isLetter(shout.charAt(shout.length() -1))) {
      System.out.println("please enter a char string.");
    }
    else {
      System.out.println(shout.toUpperCase());
      System.out.println(shout.substring(shout.length() - 3, shout.length()).toUpperCase());
      System.out.println(shout.substring(shout.length() - 3, shout.length()).toLowerCase());
      System.out.println(shout.substring(shout.length() - 2, shout.length()).toLowerCase());
      System.out.println(shout.substring(shout.length() - 1, shout.length()).toLowerCase());
    }
    // String theLine = kb.nextLine();
    // System.out.println("what do you want to shout???");
    // if (theLine < 3) {
    //   System.out.println("please enter a string longer than 3");
    // }
    // else if (!Charater.isLetter(shout.charAt(shout.length() -3))
    // || !Character.isLetter(shout.charAt(shout.length() -2))
    // || !Character.isLetter(shout.charAt(shout.length() -1))) {
    //   System.out.println("please enter a char string.");
    // }
    // else {
    //   System.out.println(shout.substring(shout.length() - 3, shout.length()).toUpperCase());
    // }
    // System.out.print("Please type one or more words: ");
    // String s1 = input.nextLine();
    // String s2 = s1.toUpperCase();
    // String s3 = s1.toLowerCase();
    //
    // if() {
    // System.out.println(s2);
    // System.out.println(s2.substring(2));
    // System.out.println(s3.substring(2));
    // System.out.println(s3.substring(3));
    // System.out.println(s3.substring(4));
    // }
    // else {
    //   System.out.println("Your entry must be at least 3 characters long.");
    //   System.out.println("and the last three characters must be letters");
    // }
  }
}
