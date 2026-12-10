public class CharacterDex {
    /* A collection of all available Characters in the game. */
    public static final Character[] ALL_CHARACTERS = {
            new Character("Carrot", 100, 1.0, 1, "GRASS", 1, 5),
            new Character("Ears", 100, .75, 1, "WATER", 2, 4),
            new Character("Slug", 80, .5, 1, "GRASS", 200, 150),
            new Character("Worm of Doom", 1, 0.5, 1, "FIRE", 255, 255),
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
            new String[]{
            " \\     /",
             "  o   o ",
             " /     \\ ", 
            "(       ) ", 
             "--------- ~~~~ " //from Lark Deaton      
            } ,
            new String[]{
            "     _____",
            " ___/ ___ \\__ ",
            "(_((_/   \\__o)" ,
                //from reddit user StoneStoryRPG on their post: https://www.reddit.com/r/IndieDev/comments/eozmpl/ascii_wurm_walk_cycle/
            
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
}
