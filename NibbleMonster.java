import java.util.Scanner;

public class NibbleMonster{
 public static void main(String[] args) {
   Scanner input = new Scanner(System.in);

   System.out.println("Monster hungry :E");
   System.out.println("Feed monster nibble :o");
   char food = input.next().charAt(0);

   if('A' <= food && food <= 'F') {
     System.out.println("YUM!");
   }
   else if('a' <= food && food <= 'f') {
     System.out.println("yum!");
   }
   else if(0 <= food && food >= 9) {
     System.out.println("m0rE f00d!");
   }
   else {
     System.out.println("Ewww! :o=" + food);
   }
  }
}
