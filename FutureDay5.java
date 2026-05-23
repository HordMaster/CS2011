import java.util.Scanner;

public class FutureDay5 {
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
    String presentDay = "";
    switch(futureDay) {
      case 0 :
      case 6:
        presentDay = "Weekend"; break;
      case 1:
      case 2:
      case 3:
      case 4:
      case 5:
        presentDay = "Weekday"; break;
      // case 6:
      //   presentDay = "Weekend"; break;
    }

    //print out results.
    System.out.println("In " + daysIntoFuture +
                      " days it will be day " + presentDay );

    input.close();
  }
}
