public class ScoopOnScope{
  public static void main(String[] args) {
    int num = 3;
    displayNum(num);
    System.out.println("Calling increaseNum()...");
    increaseNum(num);
    displayNum(num);
  }

  public static void increaseNum(int num) {
    num++;
    System.out.print("*");
    displayNum(num);
    System.out.println("*");
  }

  public static void displayNum(int num) {
    System.out.println("num is " + num);
  }
}
