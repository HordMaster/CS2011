import java.util.Scanner;

public class FutureDay4 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("What day is it today?");
    System.out.println("Enter 0 for Sunday" +
                       "\n      1 for Monday" +
                       "\n      2 for Tuesday" +
                       "\n      3 for Wednesday" +
                       "\n      4 for Thursday" +
                       "\n      5 for Friday" +
                       "\n      6 for Saturday");
    System.out.print("\ntoday: ");
    int today = input.nextInt();

    //user input to determine the amount of days into the future.
    System.out.print("how many days into the future? ");
    int daysIntoFuture = input.nextInt();

    //Calculate future day.
    int futureDay = (today + daysIntoFuture) % 7;

    //user input present day to calculate future day.
    String presentDay;
    switch(futureDay / 8) {
      case 0: presentDay = "Sunday"; break;
      case 1: presentDay = "Monday"; break;
      case 2: presentDay = "Tuesday"; break;
      case 3: presentDay = "Wendesday"; break;
      case 4: presentDay = "Thursday"; break;
      case 5: presentDay = "Friday"; break;
      case 6: presentDay = "Satday"; break;
    }
    // if (futureDay == 0)
    //   presentDay = "Sunday";
    // else if (futureDay == 1)
    //   presentDay = "Monday";
    // else if (futureDay == 2)
    //   presentDay = "Tuesday";
    // else if (futureDay == 3)
    //   presentDay = "Wednesday";
    // else if (futureDay == 4)
    //   presentDay = "Thursday";
    // else if (futureDay == 5)
    //   presentDay = "Friday";
    // else if (futureDay == 6)
    //   presentDay = "Saturday";
    //   System.out.println(presentDay);

    //print out results.
    System.out.println("In " + daysIntoFuture +
                      " days it will be day " + presentDay );

    input.close();
  }
}
