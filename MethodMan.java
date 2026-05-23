public class MethodMan {
  public static void main(String[] args){
    //System.out.println("Hello World!");
    displayHelloWorld(3);
    // String msg = getHelloWorldMsg();
    // System.out.println(msg);
  }

  public static String getHelloWorldMsg() {
    return "HELLO WORLD!";
  }

  public static void displayHelloWorld(int times) {
    for(int i= 0; i < times; i++) {
    displayHelloWorld();
    return;
    }
    //return;
  }

  public static void displayHelloWorld() {
    System.out.println(getHelloWorldMsg());
    //return;
  }
}
