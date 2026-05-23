import java.util.Scanner;

public class FutureDay {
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

    System.out.print("how many days into the future? ");
    int daysIntoFuture = input.nextInt();

    // int futureDay = (today + daysIntoFuture)
    //                  - ((today + daysIntoFuture)/7 * 7);
    int futureDay = (today + daysIntoFuture) % 7;
    String day;

    if(futureDay == 0) {
      day = "Sunday";
      System.out.println("In " + daysIntoFuture +
                        " days it will be day " + day );
      System.exit(0);
    }

    else if(futureDay == 1) {
      day = "Monday";
      System.out.println("In " + daysIntoFuture +
                        " days it will be day " + day );
      System.exit(1);
    }

    else if(futureDay == 2) {
      day = "Tuesday";
      System.out.println("In " + daysIntoFuture +
                        " days it will be day " + day );
    System.exit(2);
    }

    else if(futureDay == 3) {
      day = "Wednesday";
      System.out.println("In " + daysIntoFuture +
                        " days it will be day " + day );
      System.exit(3);
    }

    else if(futureDay == 4) {
      day = "Thursday";
      System.out.println("In " + daysIntoFuture +
                        " days it will be day " + day );
      System.exit(4);
    }

    else if(futureDay == 5) {
      day = "Friday";
      System.out.println("In " + daysIntoFuture +
                        " days it will be day " + day );
      System.exit(5);
    }

    else if(futureDay == 6) {
      day = "Saturday";
      System.out.println("In " + daysIntoFuture +
                        " days it will be day " + day );
      System.exit(6);
    }

    input.close();
  }
}
