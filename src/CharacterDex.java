public class CharacterDex {
    /* A collection of all available Characters in the game. */
    public static final Character[] ALL_CHARACTERS = {
            new Character("Carrot", 100, 1.0, 1, "GRASS", 1, 5),
            new Character("Ears", 100, .75, 1, "WATER", 2, 4),
            new Character("Ghoulie", 70, 0.7, 1, "GHOST", 4, 7),
            new Character("Hundredle", 90, 1.1, 1, "BUG", 2, 6)
    };

    // My citation average: 1 point (I have two one-point citations)
    public static final String[][] Ghoulie = {
            new String[] {
                    "    ___    ",
                    "   /   \\   ",
                    "  [ 0 0 ]_",
                    " /   o    )",
                    "[ |     ] ]",
                    "(/ (    /(/ ",
                    "    \\ /    ",
                    "    //     "
            }
    }; // citation points: 1 point, since I (Felix) created the ASCII art based off
       // inspiration
       // from this cartoon image:
       // https://www.vecteezy.com/vector-art/68551243-cartoon-ghost-with-expressionless-face-and-outstretched-arms

    public static final String[][] Hundredle = {
            new String[] {
                    " \\___/      ",
                    " /0 0\\      ",
                    " \\___/      ",
                    ">(   )<     ",
                    ">(   )<     ",
                    ">(   )-----\\",
                    " \\_________/",
                    " /||||||||\\ ",
            }
    }; // citation points: 1 point, since I (Felix) created the ASCII art based off
       // inspiration
       // from this cartoon image:
       // https://pixabay.com/illustrations/grumpy-centipede-cartoon-centipede-9957769/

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

            Ghoulie[0],
            Hundredle[0]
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

            // and delete this when Sprite is implemented
            //for (String line : ALL_SPRITES[i]) {
                //System.out.println(line);
            //}

        }
    }
}
