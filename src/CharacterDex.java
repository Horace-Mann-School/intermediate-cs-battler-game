public class CharacterDex {
    /* A collection of all available Characters in the game. */
    public static final Character[] ALL_CHARACTERS = {
            new Character("Carrot", 100, 1.0, 1, "GRASS", 1, 5),
            new Character("Ears", 100, .75, 1, "WATER", 2, 4),
            new Character("Turtle", 100, 1.25, 1, "WATER", 3, 3), //what does this mean do i just add the heigh, why is it in decimals
            new Character("Fish", 100, 1.0, 1, "WATER", 4, 2)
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
                    "   ___",
                    "  /@ @\\",
                    "  \\   /",
                    "__//|\\\\__",
                    "/ /\\|//\\ \\",
                    "\\/\\/|\\\\/\\/",
                    "  \\\\|//",
                    "   //\\\\ "
            },//turtle - viola cafagna - original art
            new String[] {
                    "     O",
                    "    O",
                    "  /\\/\\",
                    " / @  \\",
                    " \\    /",
                    "  \\  /",
                    "  /  \\",
                    " /    \\ ",
                    " ------"
            }//fish - viola cafagna - original art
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
//add your characters there add your string arrays there 
//control f for the TODOs