public class LiveBravelyInFaceOfStruggles {
  public static void main(String[] args) {
    //int count = 0
    // while(count < 5) {
    //   System.out.println("I will live bravely and beautifuly as I can");
    //   count++;
    // }
    //System.out.println("count is: " + count);

    // int count;
    // for(count = 0; count < 5; count++) {
    //   System.out.println("I will live bravely and beautifuly as I can");
    // }
    // System.out.println("count is: " + count);

    // for(char ch = 'A', i = 1; ch <= 'Z'; ch++, i++) {
    //   System.out.print(ch /*+ ". I will live bravely and beautifuly as I can"*/);
    //   if(i % 6 == 0) {
    //     System.out.println();
        //System.out.print(ch /*+ ". I will live bravely and beautifuly as I can"*/);
    //   }
    // }
    //System.out.println("count is: " + count);

    for(int i = 1; i <= 60; i++) {
      System.out.println("Day " + i);
      System.out.println("I will live bravely and beautifuly as I can");
      if(i % 5 == 0) {
        System.out.println("***though my socks are wet***");
      }
      if(i % 12 == 0) {
        System.out.println("---ouch! stepped on Legos ---");
      }
    }
  }
}
