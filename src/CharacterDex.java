public class CharacterDex {
    /* A collection of all available Characters in the game. */
    public static final Character[] ALL_CHARACTERS = {
            new Character("Carrot", 100, 1.0, 1, "GRASS", 1, 5),
            new Character("Voltorb", 120, 0.5, 50, "ELECTRIC", 35, 95),
            new Character("Azurill", 165, 0.2, 75, "WATER", 50, 45)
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
                "       ,_______.",
                "    ,-'         '-.",
                "   / '.         .' \\",
                "  /   @'-.   .-'@   \\",
                " (  ------   ------  )", 
                "  \\-----------------/",
                "   \\               /",
                "    '-.         .-' " ,
                "       '-------' "       // from Ella Yang
            },

            new String[] {
                "   ,-.       ,-.              ",
                "  (   )-----(   )             ",
                "   / '       ` \\              ",
                "  /,-.@     @,-.\\             ",
                " ((   )  O  (   ))    |\\,---. ",
                "  \\`-'       `-'/\\ |\\ |(     )",
                "   `.         ,'  \\| `| `---' ",
                "     '-------'                " // from Ella Yang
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
