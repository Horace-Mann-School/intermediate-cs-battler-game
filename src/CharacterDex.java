
public class CharacterDex {

    /* A collection of all available Characters in the game. */
    public static final Character[] ALL_CHARACTERS = {
            new Character("Carrot", 100, 1.0, 1, "GRASS", 1, 5),
            new Character("Ears", 100, .75, 1, "WATER", 2, 4)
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
                    " \\  \\ .---. .-' /  ",
                    " "
            } // Pokemon Eevee - Joan Stark https://asciiart.website/art/6659
    };

    public static void assignSprites() {

        if (ALL_CHARACTERS.length != ALL_SPRITES.length) {
            throw new IllegalStateException("Every Character must have a Sprite.");
        }

        for (int i = 0; i < ALL_CHARACTERS.length; i++) {
            Sprite sprite = new Sprite(ALL_SPRITES[i]);
            ALL_CHARACTERS[i].setSprite(sprite);
        }
    }

    public static void main(String[] args) {

        assignSprites();

        System.out.println("Available Characters:");

        for (int i = 0; i < ALL_CHARACTERS.length; i++) {
            Character character = ALL_CHARACTERS[i];

            System.out.println(character);

            for (String line : character.getSprite().getArt()) {
                System.out.println(line);
            }
        }
    }
}
