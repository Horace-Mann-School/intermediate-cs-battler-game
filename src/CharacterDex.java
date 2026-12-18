public class CharacterDex {
    /* A collection of all available Characters in the game. */
    public static final Character[] ALL_CHARACTERS = {
            new Character("Carrot", 100, 1.0, 1, new Type(ElementTypes.GRASS), 1, 5),
            new Character("Snorlax", 100, 1.0, 1,  new Type(ElementTypes.GRASS), 2, 2 ),
            new Character("Cat", 50, 0.3, 1,  new Type(ElementTypes.FIRE), 2, 5 ),
            new Character("Purrmafrost", 100, .5, 1, new Type(ElementTypes.WATER), 2, 7),
            new Character("Moltipillar", 100, .3, 1, new Type(ElementTypes.FIRE), 5, 3),
            new Character("Woodstock", 100, 1.0, 1, new Type(ElementTypes.GRASS), 5, 15),
            new Character("Tartufo", 100, 50.0, 3, new Type(ElementTypes.WATER), 20, 4)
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
        //source - https://www.asciiart.eu/art/26d512f21454369e

        },
            new String[] { "\\ '.           .'/",
                    " \\  \\ .---. .-' /  ", " "
            }, // pokemon eevee - joan stark https://asciiart.website/art/6659 
            new String[] {
                    " /\\,,,/\\       *",                                                                     
                    ">|o x o|<     //",                                                                     
                    " '-----'_____//",                                                                      
                    " |  _______ |",                                                                     
                    " '_;_'  '_;_'"
            }, // Caroline Kam
            new String[] { 
                    "              ,   ,",
                    "             /(  /(",
                    "           _(  )(  )_",
                    ".''''''',.\"          \".",
                    "> o * o <            |>",
                    "\'._____.\'-w-w------w-w\'",
            }, // Caroline Kam

            new String[] {
            "       ", //Original ASCII art by Sofia Cafagna / Woodstock (from Peanuts by Charles M. Schulz) 
            " _(\\(_",
            " <  '_)",
            "   ) (",
            "  </  )",
            "   √√", 
            },
        
            new String[] { 
            "      \\\\_______       ", //Original ASCII art by Sofia Cafagna / Tartufo
            "       /=======\\     ",
            "      |  -   -  |     ",
            "       \\  ###  /      ",
            "        XXXXXXX       ",
            " /XXXXX/       \\XXXXX\\",
            " |   /     _     \\   |",
            " |  /     |@|     \\  |",
            " | X       -       X |",
            " | X               X |",
            " | X               X |",
            " | X_______________X |",
            " (X)_______________(X)",
            "    \\             //   ",
            "   / \\           / \\  ",
            "  /   XX       XX   \\ ",
            " (    / XXXXXXX \\    ) ",
            "  XXXX           XXXX ",
            "                         "
            
            }
    };
    

    public static void main(String[] args) {
        System.out.println("Available Characters:");
        for (int i = 0; i < ALL_CHARACTERS.length; i++) {
            Character character = ALL_CHARACTERS[i];
            System.out.println(character);
            // TODO: uncomment the next lines when Sprite is implemented...
            // Sprite sprite = new Sprite(ALL_SPRITES[i]);
            // character.setSprite(new Sprite(ALL_SPRITES[i]));
            // System.out.println(character.getSprite());

            // and delete this when Sprite is implemented
            for (String line : ALL_SPRITES[i]) {
                System.out.println(line);
            }

        }
    }

    public static void printSprite (int index){
        for (String line : ALL_SPRITES[index]) {
            System.out.println(line);
        }
    }

    public static void main2(String[] args) {
        System.out.println("Available Characters:");
        for (int i = 0; i < ALL_CHARACTERS.length; i++) {
            Character character = ALL_CHARACTERS[i];
            System.out.println(character);
        }
    }
}
