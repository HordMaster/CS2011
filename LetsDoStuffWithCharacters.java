public class LetsDoStuffWithCharacters {
  public static void main(String[] args) {
    char bigA, smolA;
    bigA = 'A';//"A";//A;
    smolA = 'a';//"a";//a;

    //System.out.println(0X41);
    System.out.println('\u263B');
    System.out.println("bigA is " + bigA);
    System.out.println("smolA is " + smolA);

    char letter = 'G';
    System.out.println("Let's start with " + letter);
    System.out.println("the next letter is "+ ++letter);

    char randomLetter = (char)('A' + Math.random() * ('Z' - 'A' + 1));
    System.out.println("Theis program is brought to you by the letter "
                      + randomLetter);

    System.out.println(bigA + smolA);
    System.out.println("" + bigA + smolA + ''\u0050');
  }
}
