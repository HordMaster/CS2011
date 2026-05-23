import java.util.Scanner;

public class ICanHazString {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    String text = getTextFromUser(input);

    System.out.println("There are " + countVowels(text) + " vowles in this text");
    System.out.println("There are " + countConsonants(text)
                      + " consonants in this text");

    input.close();
  }

  public static boolean isVowel(char ch) {
    ch = Character.toUppercase(ch);
    switch(ch) {
      case 'A':
      case 'E':
      case 'I':
      case 'O':
      case 'U':
      case 'Y': return true;
    }
    return false;
  }

  public static boolean isConsonant(char ch) {
    return Character.isLetter(ch) && !isVowel(ch);
    }

  public static int countVowels(String str) {
    int count = 0;

    for(int i = 0; i < str.length(); i++) {
      char ch = str.chatAt(i);
      if(isVowel(ch)) {
        count++;
      }
    }

    return count;
  }

  public static int countConsonants(String str) {
    int count = 0;

    for(int i = 0; i < str.length(); i++) {
      char ch = str.chatAt(i);
      if(isConsonant(ch)) {
        count++;
      }

    return count;
  }

  public static String getTextFromUser(Scanner sc) {
    System.out.println("Pls enter some text: ");
    String txt = sc.nextLine();
    return txt;
  }
}
