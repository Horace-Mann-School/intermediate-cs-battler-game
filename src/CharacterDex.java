public class CharacterDex {
    /* A collection of all available Characters in the game. */
    public static final Character[] ALL_CHARACTERS = {
            new Character("Carrot", 100, 1.0, 1, "GRASS", 1, 5),
            new Character("Ears", 100, .75, 1, "WATER", 2, 4),
            new Character("Wavele", 100, 1,1, "WATER",2,1),
            new Character("Spidle", 100, 1,2, "GRASS",1,10),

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
                "                 ",
                "      OOO        ",
                "    OOOOOOO      ",
                "   OOOOOOOOO     ",
                "  OO  OOOOOOO    ",
                " OO   OOOOOOOO   ",
                " O     OxOOxOOO  ",
                "     OOO~~~~OO   ",
                "  OOOOOOOOOOOOOO ",
                "OOOOOOOOOOOOOOOOO"
            }, //  ASCII Art by Ari Berkowitz 

            new String[] {
                "              (\r\n" + //
                "               )\r\n" + //
                "              (\r\n" + //
                "        /\\  .-\"\"\"-.  /\\\r\n" + //
                "       //\\\\/  ,,,  \\//\\\\\r\n" + //
                "       |/\\| ,;;;;;, |/\\|\r\n" + //
                "       //\\\\\\;-\"\"\"-;///\\\\\r\n" + //
                "      //  \\/   .   \\/  \\\\\r\n" + //
                "     (| ,-_| \\ | / |_-, |)\r\n" + //
                "       //`__\\.-.-./__`\\\\\r\n" + //
                "      // /.-(() ())-.\\ \\\\\r\n" + //
                "     (\\ |)   '---'   (| /)\r\n" + //
                "      ` (|           |) `\r\n" + //
                "jgs     \\)           (/"
            } // ASCII art by Joan G. Stark (Spunk)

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
