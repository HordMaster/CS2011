import java.util.Scanner;

public class FeetToMeters {
  public static void main(String[] args) {
    Scanner kb = new Scanner(System.in);
    double ft;
    double m;

    System.out.print("Enter a value for feet: ");
    ft = kb.nextDouble();

    m = ft * 0.305;
    System.out.println("The conversion results is: " + m);
  }
}
