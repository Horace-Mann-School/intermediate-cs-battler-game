public class CharacterDex {
    /* A collection of all available Characters in the game. */
    public static final String[][] ALL_SPRITES = {
            new String[] {
                    "     \\)/",
                    "    --v ",
                    "   /r )",
                    "  >r./",
                    " / '  ",
                    "c_/   ", // from ms.feng
            },
            new String[] {
                    "        ,___    ",
                    "   ___/     \\   ",
                    " o|    0  ## )  ",
                    "   \\___  |## )  ",
                    "      /   \\     ",
                    "      |   |#|-- ",
                    "       \\  \\#|\\-)",
                    "     __| |      ",
                    "     /_____|    ", // from jane
            },
            new String[] {
                    "        ______________     ",
                    "___----/ ___________  \\    ",
                    "___----| | o  *  /\\_|_|_/\\ ",
                    "___--/ | |*  o  /         \\",
                    "___--\\_| |______| 0  ^  0 |",
                    "___----\\_________\\_______/ ",
                    "       |_/|_|     |_| |_|  ", // from jane
            }
    };
    public static final Character[] ALL_CHARACTERS = {
            new Character("Carrot", 100, 1.0, 1, "GRASS", 1, 5),
            new Character("Dog", 100, 1.0, 3, "FIRE", 10, 15),
            new Character("Flying Cat", 100, 0.75, 3, "WATER", 7, 20),
    };

    public static void main(String[] args) {
        System.out.println("Available Characters:");
        for (int i = 0; i < ALL_CHARACTERS.length; i++) {
            Character character = ALL_CHARACTERS[i];
            System.out.println(character);
            character.setSprite(new Sprite(ALL_SPRITES[i]));
            System.out.println(character.getSprite());
        }
    }
}
