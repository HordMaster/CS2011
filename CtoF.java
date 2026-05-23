import java.util.Scanner;

public class CtoF {
  public static void main(String[] args) {
    Scanner kb = new Scanner(System.in);
    double c;
    double f;

    System.out.print("Enter the degree in Celcius: ");
    c = kb.nextDouble();

    f = (9/5) * c + 32;
    System.out.println("The conversion results is: " + f);
  }
}
