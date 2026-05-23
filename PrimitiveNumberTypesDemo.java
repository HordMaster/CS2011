public class PrimitiveNumberTypesDemo {
  public static void main(String[] agrs) {
    byte bytey;
    //bytey = 256; too big
    //bytey = 255; still too big
    bytey = 127;
    System.out.println("bytey is " + bytey);

    bytey = 0;
    System.out.println("bytey is " + bytey);

    //bytey = -129; too small
    bytey = -128;
    System.out.println("bytey is " + bytey);

    short shorty;
    shorty = 256;
    System.out.println("shorty is " + shorty);

    shorty = -130;
    System.out.println("shorty is " + shorty);

    shorty = bytey; //should make shorty -128
    System.out.println("shorty is " + shorty);

    int eresting;
    eresting = bytey; //should make eresting -128
    System.out.println("eresting is " + eresting);

    // shorty = 0;
    // System.out.println("bytey is " + bytey);
    // System.out.println("shorty is " + shorty);
    // System.out.println("eresting is " + eresting);

    //shorty = eresting; NOPE!
    shorty = (short) eresting;
    System.out.println("shorty is " + shorty);
    System.out.println("eresting is " + eresting);

    eresting = Integer.MAX_VALUE;
    System.out.println("eresting is " + eresting);


  }
}
