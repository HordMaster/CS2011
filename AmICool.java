public class AmICool {
  public static void main(String[] args) {
    boolean isCool1, isCool2, isCool3;

    //System.out.println(Math.random() < 0.8);

    isCool1 = Math.random() < 0.7;
    isCool2 = Math.random() < 0.2;
    isCool3 = Math.random() < 0.5;


    if(isCool1 && isCool2 && isCool3) {
      System.out.print("Cool as ice.");
    }
    else if(isCool1 || isCool2 || isCool3) {
      System.out.print("Just luckwarm...");
      int impressedJudegsCount = 0;
      if(isCool1) {
        // impressedJudegsCount = impressedJudegsCount + 1;
        // impressedJudegsCount += 1;
        impressedJudegsCount++;
      }
      if(isCool2) {
        impressedJudegsCount++;
      }
      if(isCool3) {
        impressedJudegsCount++;
      }
      System.out.print("This is how man judges you impressed: "
                        + impressedJudegsCount);
      // if(isCool1 && isCool2
      // || isCool1 && isCool3
      // || isCool2 && isCool3) {
      //   System.out.print("You impressed two judges.");
      // }
      // else{
      //   System.out.print("You impressed one judge.");
      // }
      // if(isCool1 && isCool2) {
      //   System.out.print("You impressed two judges.");
      // }
      // else if(isCool1 && isCool3) {
      //   System.out.print("You impressed two judges.");
      // }
      // else if(isCool2 && isCool3) {
      //   System.out.print("You impressed two judges.");
      // }
      // else{
      //   System.out.print("You impressed one judge.");
      // }
    }
    else {
      System.out.println("Sorry: NO");
    }
  }
}
