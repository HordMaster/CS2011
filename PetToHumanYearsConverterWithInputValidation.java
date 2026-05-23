import java.util.Scanner;

public class PetToHumanYearsConverterWithInputValidation {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    final int PET_TO_HUMAN_YEARS_CONVERSION_FACTOR = 7;

    System.out.print("What is the creature's name? ");
    String creatureName = input.next();

    System.out.print("How old is " + creatureName + "? ");
    double petYears;
    petYears = input.nextDouble();

    if(petYears <= 0){
      System.out.println("What world do you live???");
      System.out.println("Age has to be positive.");
      System.exit(1);
    }

      if(petYears > 100) {
        System.out.println("Whoa, that thing should not be alive.");
        System.out.println("Unless it is a yoda???");
        System.exit(2);
      }

      System.out.println("What specie is " + creatureName + "? ");
      System.out.println("Enter: " +
                        "/n/t0 for dog" +
                        "/n/t1 for cat" +
                        "/n/t2 for human" +
                        "/n/t3 for wookie" +
                        "/n/t4 for ewoks");
      int specie = input.nextInt();

      if(specie < 0 || specie > 4) {
        System.out.println
        ("Whatever type of creature this is, we don't deal with it.");
        System.out.println("Bye");
        System.exit(3);
      }
    //else {
      double humanAgeEquivalent = petYears*PET_TO_HUMAN_YEARS_CONVERSION_FACTOR;

      System.out.println(petYears + " is " +
      humanAgeEquivalent + " in human years.");
    //}
    input.close();
  }
}
