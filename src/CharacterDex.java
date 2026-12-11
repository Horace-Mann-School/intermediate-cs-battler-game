public class CharacterDex {
    /* A collection of all available Characters in the game. */
    public static final Character[] ALL_CHARACTERS = {
            new Character("Carrot", 100, 1.0, 1, "GRASS", 1, 5),
            new Character("Ears", 100, .75, 1, "WATER", 2, 4),
            new Character("Bulbasour", 100, .65, 1, "GRASS", 10, 1),
            new Character("Pumpkin",100,.60,1,"FIRE",1,10),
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
            new String[] { "\\ '.           .'/",
                    " \\  \\ .---. .-' /  ", " "
            }, // pokemon eevee - joan stark https://asciiart.website/art/6659 
            new String[] {
                " `;,;.;,;.;.'\r\n" + //
                "              ..:;:;::;: \r\n" + //
                "        ..--''' '' ' ' '''--.  \r\n" + //
                "      /' .   .'        '.   .`\\\r\n" + //
                "     | /    /            \\   '.|\r\n" + //
                "     | |   :             :    :|\r\n" + //
                "   .'| |   :             :    :|\r\n" + //
                " ,: /\\ \\.._\\ __..===..__/_../ /`.\r\n" + //
                "|'' |  :.|  `'          `'  |.'  ::.\r\n" + //
                "|   |  ''|    :'';          | ,  `''\\\r\n" + //
                "|.:  \\/  | /'-.`'   ':'.-'\\ |  \\,   |\r\n" + //
                "| '  /  /  | / |...   | \\ |  |  |';'|\r\n" + //
                " \\ _ |:.|  |_\\_|`.'   |_/_|  |.:| _ |\r\n" + //
                "/,.,.|' \\__       . .      __/ '|.,.,\\\r\n" + //
                "     | ':`.`----._____.---'.'   |\r\n" + //
                "l42   \\   `:\"\"\"-------'\"\"' |   |\r\n" + //
                "       ',-,-',             .'-=,=, "
            }, //by Ultramarine Rain, Lunatic 42 on ascii art 
            new String[]{
              "         _ _          ",
              "        (   )         ",
              "   .-.-  - -  -.-.     ",
              "  /  /  / |   \\ \\ \\   ",
              " |  |  |  |  |  |  |   ",
              " |  |  |  |  |  |  |   ",
              "  \\ \\ \\ |   /  /  /   ",
              "   .-.-  - -  -.-.     "
            }  //pumpkin by me. 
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
}
