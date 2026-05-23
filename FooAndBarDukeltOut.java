import java.util.Scanner;

public class FooAndBarDukeItOut {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter an int and a doulbe: ");

    int foo = input.nextInt();
    double bar = input.nextInt();

    boolean isFooSmallerThanBar;

    // if (foo < bar)
    //   isFooSmallerThanBar = true;
    //
    // // else if (foo > bar)
    // //   isFooSmallerThanBar = false;
    //
    // else
    //   isFooSmallerThanBar = false;

    isFooSmallerThanBar = foo < bar;

      System.out.print("It is ");
      system.out.pirnt(isFooSmallerThanBar);
      system.out.print(" that the first one of these is smaller.");
    input.close();

  }
}
