import java.util.Scanner;

public class PetToHumanYearsConverter {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    final int PET_TO_HUMAN_YEARS_CONVERSION_FACTOR = 7;

    System.out.print("How old is your pet?");
    double petYears;
    petYears = input.nextDouble();

    double humanAgeEquivalent = petYears*PET_TO_HUMAN_YEARS_CONVERSION_FACTOR;

    System.out.println(petYears + " is " +
                      humanAgeEquivalent + " in human years.");

    input.close();
  }
}
