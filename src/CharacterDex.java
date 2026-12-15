public class CharacterDex {
    /* A collection of all available Characters in the game. */
    public static final Character[] ALL_CHARACTERS = {
            new Character("Carrot", 100, 1.0, 1, "GRASS", 1, 5),
            new Character("Ears", 100, .75, 1, "WATER", 2, 4),
            new Character("Purrmafrost", 100, .5, 1, "WATER", 3, 8),
            new Character("Moltipillar", 100, .3, 1, "FIRE", 6, 3)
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
                "\\ '.           .'/",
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
                "> o * o <              |>",
                "\'._____.\'-w-w------w-w\'",
        } // Caroline Kam
    };

    public static void main(String[] args) {
        System.out.println("Available Characters:");
        for (int i = 0; i < ALL_CHARACTERS.length; i++) {
            Character character = ALL_CHARACTERS[i];
            System.out.println(character);
            Sprite sprite = new Sprite(ALL_SPRITES[i]);
            character.setSprite(sprite);
            System.out.println(character.getSprite());

        }
    }

}
