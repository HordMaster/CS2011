import java.util.Scanner;

public class Seasons {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter month as number? ");

    int amountOfMonths = input.nextInt();
    String months;
    
    switch(amountOfMonths) {
      case 1: months = "January"; break;
      case 2: months = "Febuary"; break;
      case 3: months = "March"; break;
      case 4: months = "April"; break;
      case 5: months = "May"; break;
      case 6: months = "June"; break;
      case 7: months = "July"; break;
      case 8: months = "August"; break;
      case 9: months = "September"; break;
      case 10: months = "October"; break;
      case 11: months = "November"; break;
      case 12: months = "December"; break;
    }

    // System.out.println("Enter 1 for January" +
    //                   "\n      2 for Febuary" +
    //                   "\n      3 for March" +
    //                   "\n      4 for April" +
    //                   "\n      5 for May" +
    //                   "\n      6 for June" +
    //                   "\n      7 for July" +
    //                   "\n      8 for August" +
    //                   "\n      9 for September" +
    //                   "\n      10 for October" +
    //                   "\n      11 for November" +
    //                   "\n      12 for December");
    //
    //   System.out.print("\nEnter month as number? ");
    //   int months = input.nextInt();

      int numOfMonths = input.nextInt();

      String month;
      switch(numOfMonths) {
        case 12:
        case 1:
        case 2: month = "Winter"; break;
        case 3:
        case 4:
        case 5:month = "Spring"; break;
        case 6:
        case 7:
        case 8:month = "Summer"; break;
        case 9:
        case 10:
        case 11: month = "Autumn"; break;
        default: month = "Month number must be between 1 and 12";
      }

      //print out results
      System.out.println(amountOfMonths + " is in " + month);
  }
}
