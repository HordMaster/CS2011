//Andy Voong
public class BeepBoop {
  public static void main(String[] args) {
    for(int num = 1; num<= 100; num++) {
      int beep = num % 3;
      int boop = num % 5;
      int beepBoop = num % 15;

      if (beep == 0) {
       System.out.println("BEEP");
     } else if (boop == 0){
       System.out.println("BOOP");
     } else if (beepBoop == 0) {
       System.out.println("BEEPBOOP");
     } else {
       System.out.println(num);
     }
      // if(num % 3 == 0 && num % 5 == 0) {
      //   System.out.println("BeepBoop");
      // }
      // else if(num % 3 == 0) {
      //   System.out.println("Beep");
      // }
      // else if(num % 5 == 0) {
      //   System.out.println("Boop");
      // }
      // else {
      //   System.out.println(num);
      // }
    }
  }
}
