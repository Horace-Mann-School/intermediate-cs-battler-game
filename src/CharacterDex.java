public class CharacterDex {
    /* A collection of all available Characters in the game. */
    public static final Character[] ALL_CHARACTERS = {
            new Character("Carrot", 100, 1.0, 1, "GRASS", 1, 5),
            new Character("Snorlax", 100, 1.0, 1, "GRASS", 2, 2 ),
            new Character("Cat", 50, 0.3, 1, "FIRE", 2, 5 ),
    };
    public static final String[][] ALL_SPRITES = {
            new String[] {
                    "     \\)/",
                    "    --v ",
                    "   /r )",
                    "  >r./",
                    " / '  ",
                    "c_/   " // from ms.feng 
            },

            new String[] { 
 "//\\                       //\\     ",  
 "//  \\                    //  \\    ",
 "|    \\                  //    |    ",
 "    .----------------------.        ",   
 "  (                          )      ",
 " |       --           --      |     ",
 "             ^     ^                ", 
 "            \\____//                ",
 "   \\_______________________//      ",   
 " //|      |             |       |\\ ", 
 "// |      |             |         \\",
 "| |       |             |       | | ",
 "   (      |             |     )     ",
 "   |       |           |      |     ",  
 "  |         \\ ______ //        |   ",
 "    \\                      //      ",
 "  |                           |     ",
 "  |                           |     ",
 "  \\                         //     ",
 "  (     )                 (     )   ",
 "(       )---------------(       )   ",
 " \\     //              \\     //   ",
   "v  v                     v  v     ",
  //made by katherine zhang
            },

        new String[] { 
          "     /\\_/\\  (",
          "    ( ^.^ ) _) ",
          "      \\\"/  (   ",
          "    ( | | )    ",
          "   (__d b__)   ",
        }
        //source - https://www.asciiart.eu/art/26d512f21454369e

    };
    

    public static void main(String[] args) {
        System.out.println("Available Characters:");
        for (int i = 0; i < ALL_CHARACTERS.length; i++) {
            Character character = ALL_CHARACTERS[i];
            System.out.println(character);
            // TODO: uncomment the next lines when Sprite is implemented...
            Sprite sprite = new Sprite(ALL_SPRITES[i]);
            character.setSprite(new Sprite(ALL_SPRITES[i]));
            System.out.println(character.getSprite());
        
            
        }
    }
}
