//Andy Voong

import java.util.Scanner;

public class AdventureGame {
  public static void main(String[] args) {
    Scanner inout = new Scanner(System.in);
    System.out.println("Welcome to a Text Duel.");
    System.out.print("Type Start to start or type Exit to exit. ");
    String duel = inout.next();
//Duel starts
    if(duel.equals("Start") || duel.equals("start")) {
      System.out.println("You are now dueling Seto Kaiba");
      System.out.println("DUEL");
      System.out.println("Kaiba goes first");
      System.out.println("Kaiba summons Hitosu-Me Giant");
      System.out.println("Kaiba ends his turn");
      System.out.println("Your turn. You draw.");
      System.out.println(" Your hand consist of: ");
      System.out.println("Winged Dragon, Guardian of the Fortress (type 1)");
      System.out.println("Sangan (type 2)");
      System.out.println("Rude Kaiser (type 3)");
      System.out.println("Left Leg of the Forbidden One (type 4)");
      System.out.println("Left Arm of the Forbidden One (type 5)");
      System.out.print("What do you want to summon? or Do you want to end?"
                      + "(type end) ");
      String monster1 = inout.next();
//Turn 1
      if(monster1.equals("1")) {
        System.out.println("You summon Winged Dragon, Guardian of the Fortress"
                          + "(1200/1000)" + " you attack Hitosu-Me Giant.");
        System.out.println("You destroy Hitosu-Me Giant");
        System.out.println("Kaiba takes 200 life points");
        System.out.println("Kaiba's life points(1800)");
        System.out.println("Your life points (2000)");
        System.out.println("You end your turn");
        System.out.println("Kaiba draws");
        System.out.println("Kaiba summons Saggi the Dark Clown(600/1500)");
        System.out.println("kaiba activates a spell card"
                          + " Negative Nnergy Generator");
        System.out.println("Kaiba attacks and destroy your monster");
        System.out.println("Kaiba ends his turn");
        System.out.println("You draw. You draw Right Leg of the Forbidden One");
        System.out.println(" Your hand consist of: ");
        System.out.println("Right Leg of the Forbidden One (type 1)");
        System.out.println("Rude Kaiser (type 2)");
        System.out.println("Sangan (type 3)");
        System.out.println("Left Leg of the Forbidden One (type 4)");
        System.out.println("Left Arm of the Forbidden One (type 5)");
        System.out.print("What do you want to set face down? or"
                          + " Do you want to end? (type end) ");
        String monster2 = inout.next();
//Turn 2
        if(monster2.equals("3")) {
          System.out.println("You set Sangan face down");
          System.out.println("You end your turn");
          System.out.println("Kaiba draws.");
          System.out.println("Kaiba attacks with Saggi. Kaiba ends his turn.");
          System.out.println("Your turn. You draw Battle Steer");
          System.out.println("Your hand consist of: ");
          System.out.println("Right Leg of the Forbidden One (type 1),");
          System.out.println("Battle Steer (type 2),");
          System.out.println("Rude Kaiser (type 3),");
          System.out.println("Left Leg of the Forbidden One (type 4),");
          System.out.println("Left Arm of the Forbidden One (type 5)");
          System.out.print("What do you want to set face down? or"
                            + " Do you want to end? (type end) ");
          String monster3 = inout.next();
//Turn 3
          if(monster3.equals("2")) {
            System.out.println("You set Battle Steer face down");
            System.out.println("You end your turn");
            System.out.println("Kaiba draws");
            System.out.println("Kaiba attacks with Saggi");
            System.out.println("Kaiba ends his turn");
            System.out.println("Your turn. You draw Torike");
            System.out.println("Your hand consist of: ");
            System.out.println("Right Leg of the Forbidden One (type 1)");
            System.out.println("Left Arm of the Forbidden One (type 2)");
            System.out.println("Rude Kaiser (type 3)");
            System.out.println("Left Leg of the Forbidden One (type 4)");
            System.out.println("Torike (type 5)");
            System.out.print("What do you want to set face down? or"
                            + " Do you want to end? (type end) ");
            String monster4 = inout.next();
//Turn 4
            if(monster4.equals("5")) {
              System.out.println("You set Torike face down");
              System.out.println("You end your turn");
              System.out.println("Kaiba draws");
              System.out.println("kaiba attacks with Saggi");
              System.out.println("Kaiba ends his turn");
              System.out.println("Your turn. You draw Gaia The Fierce Knight");
              System.out.println("Your hand consist of: ");
              System.out.println("Left Leg of the Forbidden One (type 1)");
              System.out.println("Gaia The Fierce Knight (type 2)");
              System.out.println("Left Arm of the Forbidden One (type 3)");
              System.out.println("Rude Kaiser (type 4)");
              System.out.println("Right Leg of the Forbidden One (type 5)");
              System.out.print("What do you want to summon? or"
                              + " Do you want to end? (type end) ");
              String monster5 = inout.next();
//Turn 5
              if(monster5.equals("2")) {
                System.out.println("You Summon Gaia The Fierce Knight");
                System.out.println("You attack Saggi");
                System.out.println("Your life points(1600)");
                System.out.println("Kaiba's life points(1300)");
                System.out.println("You end your turn");
                System.out.println("Kaiba draws");
                System.out.println("Kaiba summons Blue-Eyes White Dragon");
                System.out.println("Kaiba attacks Gaia");
                System.out.println("Your life points(900)");
                System.out.println("Kaiba's life points(1300)");
                System.out.println("Kaiba ends his turn");
                System.out.println("Your turn. You draw");
                System.out.println("Your hand consist of: ");
                System.out.println("Left Leg of the Forbidden One (type 1)");
                System.out.println("Horn Imp (type 2)");
                System.out.println("Left Arm of the Forbidden One (type 3)");
                System.out.println("Rude Kaiser (type 4)");
                System.out.println("Right Leg of the Forbidden One (type 5)");
                System.out.print("What do you want to set face down? or"
                                + " Do you want to end? (type end) ");
                String monster6 = inout.next();
//Turn 6
                if(monster6.equals("2")) {
                  System.out.println("You set Horn Imp face down");
                  System.out.println("You end your turn");
                  System.out.println("Kaiba draws");
                  System.out.println("Kaiba attack with Blue-Eyes");
                  System.out.println("Kaiba ends his turn");
                  System.out.println("Your turn. You draw Beaver Warrior");
                  System.out.println("Your hand consist of: ");
                  System.out.println("Right Leg of the Forbidden One (type 1)");
                  System.out.println("Left Arm of the Forbidden One (type 2)");
                  System.out.println("Rude Kaiser (type 3)");
                  System.out.println("Left Leg of the Forbidden One (type 4)");
                  System.out.println("Beaver Warrior (type 5)");
                  System.out.print("What do you want to set face down? or"
                                  + " Do you want to end? (type end) ");
                  String monster7 = inout.next();
//Turn 7
                  if(monster7.equals("5")) {
                    System.out.println("You set Beaver Warrior face down");
                    System.out.println("You end your turn");
                    System.out.println("Kaiba draws");
                    System.out.println("Kaiba attaks with Blue-Eyes");
                    System.out.println("Kaiba ends his turn");
                    System.out.println("Your turn. You draw "
                                  + "Swords of Revealing Light (Spell Card)");
                    System.out.println("Your hand consist of: ");
                    System.out.println("Swords of Revealing Light (Spell Card) "
                                  +"(type 1)");
                    System.out.println("Rude Kaiser (type 2)");
                    System.out.println("Left Leg of the Forbidden One (type 3)");
                    System.out.println("Right Leg of the Forbidden One (type 4)");
                    System.out.println("Left Arm of the Forbidden One (type 5)");
                    System.out.print("What do you want to set face down/ativate?"
                                    + " or Do you want to end (type end)? ");
                    String monster8 = inout.next();
//Turn 8
                    if(monster8.equals("1")) {
                      System.out.println("You ativate Swords of Revealing Light"
                      + " Kaiba can not attack for 3 turns");
                      System.out.println("You end your turn");
                      System.out.println("Kaiba draws");
                      System.out.println("Kaiba ends");
                      System.out.println("Your turn. You draw"
                          + " Right Arm of the Forbidden One");
                      System.out.println("Your hand consist of: ");
                      System.out.println("Right Arm of the Forbidden One (type 1)");
                      System.out.println("Rude Kaiser (type 2)");
                      System.out.println("Left Leg of the Forbidden One (type 3)");
                      System.out.println("Right Leg of the Forbidden One (type 4)");
                      System.out.println("Left Arm of the Forbidden One (type 5)");
                      System.out.print("What do you want to set face down?"
                                      + " or Do you want to end (type end)? ");
                      String monster9 = inout.next();
//Turn 9
                      if(monster9.equals("2")) {
                        System.out.println("You set Rude Kaiser");
                        System.out.println("You end your turn");
                        System.out.println("Kaiba draws");
                        System.out.println("Kaiba summons Judge Man");
                        System.out.println("Kaiba attacks your face down");
                        System.out.println("Kaiba ends his turn");
                        System.out.println("Your turn. You draw "
                        + " Dark Magician");
                        System.out.println("Your hand consist of: ");
                        System.out.println("Left Arm of the Forbidden One (type 1)");
                        System.out.println("Right Leg of the Forbidden One (type 2)");
                        System.out.println("Dark Magician (type 3)");
                        System.out.println("Left Leg of the Forbidden One (type 4)");
                        System.out.println("Right Arm of the Forbidden One (type 5)");
                        System.out.print("What do you want to Summon?"
                                        + " or Do you want to end (type end)? ");
                        String monster10 = inout.next();
//Turn 10
                        if(monster10.equals("3")) {
                          System.out.println("You summon Dark Magician");
                          System.out.println("You attack and destroy Judge Man");
                          System.out.println("Your life points(900)");
                          System.out.println("kaiba's life points(1000)");
                          System.out.println("You end your turn");
                          System.out.println("Kaiba draws");
                          System.out.println("Kaiba summons his second"
                          + "Blue-Eyes White Dragon");
                          System.out.println("Kaiba attcks your Dark Magician");
                          System.out.println("Your life points(400)");
                          System.out.println("Kaiba's life points(1000)");
                          System.out.println("Kaiba ends his turn");
                          System.out.println("Your turn you draw "
                          + "Exodia the Forbidden One");
                          System.out.println("Your hand consist of: ");
                          System.out.println("Exodia the Forbidden One");
                          System.out.println("Right Arm of the Forbidden One");
                          System.out.println("Left Arm of the Forbidden One");
                          System.out.println("Right Leg of the Forbidden One");
                          System.out.println("Left Leg of the Forbidden One");
                          System.out.println("Due to Exodia the Forbidden One's"
                          + " effect by assembling all the pieces of Exodia"
                          + " you automaticlly win the duel");
                          System.out.println("Your life points(400)");
                          System.out.println("Kaiba's life points(0)");
                          System.out.println("YOU WIN!!!!");
                          System.out.println("Thank you for playing!");
                          System.exit(10);
//End of duel
                        }
                        else{
                          System.out.println("Kaiba Summons Blue-Eyes White Dragon");
                          System.out.println("Kaiba attacks with Blue-Eyes");
                          System.out.println("Kaiba's life points(2000)");
                          System.out.println("Your life poiints(0)");
                          System.out.println("You lose.");
                          System.out.println("Thank you for playing!");
                          System.exit(9);
                        }
                      }
                      else{
                        System.out.println("Kaiba Summons Blue-Eyes White Dragon");
                        System.out.println("Kaiba attacks with Blue-Eyes");
                        System.out.println("Kaiba's life points(2000)");
                        System.out.println("Your life poiints(0)");
                        System.out.println("You lose.");
                        System.out.println("Thank you for playing!");
                        System.exit(8);
                      }
                    }
                    else{
                      System.out.println("Kaiba Summons Blue-Eyes White Dragon");
                      System.out.println("Kaiba attacks with Blue-Eyes");
                      System.out.println("Kaiba's life points(2000)");
                      System.out.println("Your life poiints(0)");
                      System.out.println("You lose.");
                      System.out.println("Thank you for playing!");
                      System.exit(7);
                    }
                  }
                  else{
                    System.out.println("Kaiba Summons Blue-Eyes Abyss Dragon");
                    System.out.println("Kaiba attacks with "
                                      + "Blue-Eyes Abyss Dragon");
                    System.out.println("Kaiba attacks you directly with "
                                      + "Blue-Eyes");
                    System.out.println("Kaiba's life points(2000)");
                    System.out.println("Your life poiints(0)");
                    System.out.println("You lose.");
                    System.out.println("Thank you for playing!");
                    System.exit(7);
                  }
                }
                else{
                  System.out.println("Kaiba Summons Blue-Eyes White Dragon");
                  System.out.println("Kaiba attacks with "
                                    + "Blue-Eyes White Draong");
                  System.out.println("Kaiba's life points(2000)");
                  System.out.println("Your life poiints(0)");
                  System.out.println("You lose.");
                  System.out.println("Thank you for playing!");
                  System.exit(6);
                }
              }
              else{
                System.out.println("Kaiba Summons Blue-Eyes White Dragon");
                System.out.println("Kaiba attacks with Blue-Eyes No.1.");
                System.out.println("Kaiba attacks you directly with "
                                  + "Blue-Eyes No.2");
                System.out.println("Kaiba's life points(2000)");
                System.out.println("Your life poiints(0)");
                System.out.println("You lose.");
                System.out.println("Thank you for playing!");
                System.exit(5);
              }
            }
            else{
              System.out.println("Kaiba Summons Blue-Eyes Jet Dragon");
              System.out.println("Kaiba attacks with Saggi.");
              System.out.println("Kaiba attacks you directly.");
              System.out.println("Kaiba's life points(2000)");
              System.out.println("Your life poiints(0)");
              System.out.println("You lose.");
              System.out.println("Thank you for playing!");
              System.exit(4);
            }
          }
          else{
            System.out.println("Kaiba Summons Blue-Eyes White Dragon");
            System.out.println("Kaiba attacks with Saggi.");
            System.out.println("Kaiba attcks you directly"
                            + "with Blue-Eyes White Dragon");
            System.out.println("Kaiba's life points(1800)");
            System.out.println("Your life poiints(0)");
            System.out.println("You lose.");
            System.out.println("Thank you for playing!");
            System.exit(3);
          }
        }

        else{
          System.out.println("Kaiba Summons Dragon Spirit of White");
          System.out.println("Kaiba attacks you directly.");
          System.out.println("Kaiba's life points(2000)");
          System.out.println("Your life poiints(0)");
          System.out.println("You lose.");
          System.out.println("Thank you for playing!");
          System.exit(2);
        }
      }

      else{
        System.out.println("Kaiba Summons Blue-Eyes White Dragon and activates"
                          + " Polymerization to fusion summon"
                          + " Blue-Eyes Ultimate Dragon(4500/3800)");
        System.out.println("Kaiba attacks you directly.");
        System.out.println("Kaiba's life points(2000)");
        System.out.println("Your life poiints(0)");
        System.out.println("You lose.");
        System.out.println("Thank you for playing!");
        System.exit(1);
      }
    }

    else{
      System.out.println("Thank you for your support");
      System.exit(0);
    }
  }
}
