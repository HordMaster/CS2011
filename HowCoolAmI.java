public class HowCoolAmI {
  public static void main(String[] args) {
    // int randomNum = (int)(5+ Math.random() * 5);
    // System.out.println(randomNum);
    int coolnessScore = (int)(1 + Math.random() * 100);

    System.out.println("You are " + coolnessScore + " out of 100.");

    String msg; // = "";

    //need to assign the right value to masg.
    switch(coolnessScore / 10) {
      case 0: msg = //"feelsbirthdayman"; break;
      case 10: msg = //"Cool as ice."; break;
      case 9: msg = //"Cool as ice."; break;
      case 8: msg = "Cool as ice."; break;
      //   case 7: msg = //"Just luckwarm..."; break;
      //   case 6: msg = //"Just luckwarm..."; break;
      case 5: msg = "Just luckwarm..."; break;
      default: msg = "SORRY: NOT AT ALL :(";
    }

    // switch(coolnessScore / 10) {
    //   case 10: msg = //"Cool as ice."; break;
    //   case 9: msg = //"Cool as ice."; break;
    //   case 8: msg = "Cool as ice."; break;
    //   case 7: msg = //"Just luckwarm..."; break;
    //   case 6: msg = //"Just luckwarm..."; break;
    //   case 5: msg = "Just luckwarm..."; break;
    //   case 4: msg = //"SORRY: NOT AT ALL :("; break;
    //   case 3: msg = //"SORRY: NOT AT ALL :("; break;
    //   case 2: msg = //"SORRY: NOT AT ALL :("; break;
    //   case 1: msg = //"SORRY: NOT AT ALL :("; break;
    //   case 0: msg = "SORRY: NOT AT ALL :("; break;
    //   default: msg = "This should not happen.";
    // }


    // if(coolnessScore >= 80) {
    //   msg = "Cool as ice.";
    // }
    // else if(coolnessScore >= 50) {
    //   msg = "Just lukewarm...";
    // }
    // else {
    //   msg = "SORRY NOT AT ALL :(";
    // }

    System.out.println("how cool is that? " + msg);
  }
}

//[min,max] = (int)(min + math.random()*(max-min+1))
