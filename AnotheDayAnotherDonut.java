public class AnotheDayAnotherDonut {
  public static void main(String[] args) {
    final int MIN_PER_DAY = 3;
    final int MAX_PER_DAY = 12;
    final int BAKERS_DOZEN = 13;
    final int TARGET = 2 * BAKERS_DOZEN;

    System.out.println("\nLet's bake some donuts!\n");
    String donuts = "";
    int targetCount = 0;
    for(int day = 1; day <= 7; day++) {
      System.out.print("Day " + day +":");
      int numDonuts =
      (int)(MIN_PER_DAY + Math.random() * (MAX_PER_DAY - MIN_PER_DAY + 1));
      //System.out.println("We backed " + numDonuts + " donuts");

      for(int d = numDonuts; d > 0; d--) {
        System.out.print("o");
        donuts += "o";
      }
      System.out.println();
      if(donuts.length() >= TARGET) {
        System.out.println("Woohoo! We het the target for the week!!!!");
        donuts = "";
        targetCount++;
      }
    }

    System.out.println("Number of times we made the target this week: "
                      + targetCount);

    //   for(int d = numDonuts; d > 0; d--) {
    //     System.out.print("o");
    //   }
    //   System.out.println();
    // }

    //   for(int d = 0; d < numDonuts; d++){
    //     System.out.print("o");
    //   }
    //   System.out.println();
    // }

    System.out.println("\nG R A N N Y' S  D O N U T S  F O R V E R");
  }
}
