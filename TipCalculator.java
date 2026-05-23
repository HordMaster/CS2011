import java.util.Scanner;

public class TipCalculator {
  public static void main(String[] args) {
    Scanner kb = new Scanner(System.in);
    double subTotal;
    double gRate;
    double total;
    double g;

    System.out.print("Enter subtotal and gratuity rate: ");
    subTotal = kb.nextDouble();
    gRate = kb.nextDouble() / 100;

    g = subTotal * gRate;
    total = g + subTotal;

    System.out.println("The gratuity: " + g + ", the total is: " + total);
  }
}
