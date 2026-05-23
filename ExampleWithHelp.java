
public class ExampleWithHelp {
  public static void main(String[] args) {


    if(args.length != 0 && args[0].equals("-help")) {
      displayHelp();
    }

    System.out.println("So, you don't need help.");

  }

  public static void displayHelp() {
    System.out.println("Help");
  }
}
