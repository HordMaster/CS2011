import java.util.Scanner;

public class CrankyInputMonster {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("What does your mom call you? ");
    String name = input.next();
    input.nextline();
    //input.reset();
    //System.out.print(name + 1000);
    System.out.print(name + "...");
    System.out.println(" Yikes! Sorry your mom does not love you...");

    System.out.print("What is your favorite (whole) number? ");
    int favoriteNumber = input.nextInt();
    System.out.println("How original!");

    System.out.print("Say, " + name + ", what's your GPA? ");
    double gpa = input.nextDouble();
    System.out.println("Yeah, I wouldn't expect much of you...");

    input.close();
  }
}
