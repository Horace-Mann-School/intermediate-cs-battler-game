public class CharacterDex {
    /* A collection of all available Characters in the game. */
    public static final Character[] ALL_CHARACTERS = {
            new Character("Princess Peppa", 100, 0.5, 1, "FIRE", 1, 5),
            new Character("Pumpkin", 100, .75, 1, "GRASS", 1, 5),
            new Character("Carrot", 100, 1.0, 1, "GRASS", 1, 5),
            new Character("Ears", 100, .75, 1, "WATER", 2, 4)
    };
    public static final String[][] ALL_SPRITES = {
            new String[] {
                            "      `     `   `        ",                                           
                            "       \\ `  /`  //      ",                                                
                            "        \\o`/o `o/       ",                                               
                            "         \\     /        ",                                              
                            "      ----------         ",                                              
                            "   /o o   0  0  `        ",                                               
                            "  |    /     __  \\      ",                                               
                            "   \\\\ /     (__)  \\   ",                                              
                            "     |            |      ",                                               
                            "      \\ \\___/    /     ",                                               
                            "       \\ ______ /       "
                                                         
                                           
                                                     
            },
            //Princess Peppa --- Emma W
            //The drawing completely my own. Points: 1


            new String[] {
                    "                %           ",                                                      
                    "              /%%           ",                                                                                                                       
                    "             /             ",                                                     
                    "        /\\ //\\\\ /\\    ",                                                         
                    "     \\\\ /  /    \\  \\ //  ",                                      
                    "    \\  /   /    \\   \\  /   ",                      
                    "   \\   /   /    \\   \\  /  ",                
                    "   \\   /   /    \\   \\  /  ",                   
                    "   \\   /   /    \\   \\  /  ",            
                    "   \\   /   /    \\   \\  /   ",          
                    "    \\  /   /    \\   \\ /     ",                
                    "     \\_/___/____\\___\\/    "

                    //The drawing completely my own. Points: 1


            }, // pumpkin --- Emma W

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
            } // pokemon eevee - joan stark https://asciiart.website/art/6659 
    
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
