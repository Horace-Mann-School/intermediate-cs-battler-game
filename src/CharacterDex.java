import java.nio.file.WatchService;

public class CharacterDex {
    /* A collection of all available Characters in the game. */
    public static final Character[] ALL_CHARACTERS = {
            new Character("Carrot", 100, 1.0, 1, "GRASS", 1, 5),
            new Character("Ears", 100, .75, 1, "WATER", 2, 4),
            new Character("Pikachu", 60, 0.4, 7, "ELECTRIC", 50, 20),
            new Character("Charmander", 60, 0.4, 7, "FIRE", 50, 20)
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
                                ",     ,_\r\n" + //
                                "|`\\    `;;,            ,;;'\r\n",
                                "|  `\\    \\ '.        .'.'\r\n",
                                "|    `\\   \\  '-\"\"\"\"-' /\r\n",
                                "`.     `\\ /          |`\r\n",
                                "  `>    /;   _     _ \\\r\n",
                                "   /   / |       .    ;\r\n",
                                "  <  (`\";\\ ()   ~~~  (/_\r\n",
                                "   ';;\\  `,     __ _.-'` )\r\n",
                                "     >;\\          `   _.'\r\n",
                                "     `;;\\          \\-'\r\n",
                                "       ;/           \\ _\r\n",
                                "       |   ,\"\".     .` \\\r\n",
                                "       |      _|   '   /\r\n",
                                "        ;    /\")     .;-,\r\n",
                                "         \\    /  __   .-'\r\n",
                                "          \\,_/-\"`  `-'\r\n"  // from royce
            }, // pokemon  pikachu - Joan Stark https://asciiart.website/art/6588
            new String[] {
            "              _.--\"\"`-..",
            "            ,'          `.",
            "          ,'          __  `.",
            "         /|          \" __   \\",
            "        , |           / |.   .",
            "        |,'          !_.'|   |",
            "      ,'             '   |   |",
            "     /              |`--'|   |",
            "    |                `---'   |",
            "     .   ,                   |                       ,\".",
            "      ._     '           _'  |                    , ' \\ `",
            "  `.. `.`-...___,...---\"\"    |       __,.        ,`\"   L,|",
            "  |, `- .`._        _,-,.'   .  __.-'-. /        .   ,    \\",
            "-:..     `. `-..--_.,.<       `'      / `.        `-/ |   .",
            "  `,         \"\"\"\"'     `.              ,'         |   |  ',,",
            "    `.      '            '            /          '    |'. |/",
            "      `.   |              \\       _,-'           |       ''",
            "        `._'               \\   '\"\\                .      |",
            "           |                '     \\                `._  ,'",
            "           |                 '     \\                 .'|",
            "           |                 .      \\                | |",
            "           |                 |       L              ,' |",
            "           `                 |       |             /   '",
            "            \\                |       |           ,'   /",
            "          ,' \\               |  _.._ ,-..___,..-'    ,'",
            "         /     .             .      `!             ,j'",
            "        /       `.          /        .           .'/",
            "       .          `.       /         |        _.'.'",
            "        `.          7`'---'          |------\"'_.'",
            "       _,.`,_     _'                ,''-----\"'",
            "   _,-_    '       `.     .'      ,\\",
            "   -\" /`.         _,'     | _  _  _.|",
            "    \"\"--'---\"\"\"\"\"'        `' '! |! /",
            "                            `\" \" -'" // from royce
        } // pokemon Charmander - Charlitos https://asciiart.website/art/7722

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
