public class TestSprite {
    public static void main(String[] args) {
        String[] fish = {//change to fish
        "      O",
        "    O",
        "  /\\/\\",
        " / @  \\",
        " \\    /",
        "  \\  /",
        "  /  \\",
        " /    \\ ",
        " ------"
        };
        Sprite sprite = new Sprite(fish);

        // Test 1: Create a Sprite and validate height and width > 0 
        boolean condition = sprite.getHeight()>0;
        check("Test 1: height>0", condition);
        condition = sprite.getWidth()>0;
        check("Test 1: width>0", condition);
        String[] art = null;
        checkRejected("Test 1: Art that is null is rejected", art);
        art = new String[0];
        checkRejected("Test 1: Art with zero rows is rejected", art);
        art = new String[] { "", ""};
        checkRejected("Test 1: Art containing only empty rows is rejected", art); 

        // Test 2: Create a Sprite and validate height < Screen.HEIGHT
        condition = sprite.getHeight()<Screen.HEIGHT;
        check("Test 2: height < Screen.HEIGHT", condition);
        art = new String[Screen.HEIGHT];
        for(int i = 0; i<art.length; i++) {
            art[i] = "A";
        }
        checkRejected("Test 2: Art with height >= screen's height is rejected", art);

        // Test 3: Create a Sprite and validate width < Screen.WIDTH / 2 
        condition = sprite.getWidth()<Screen.WIDTH/2;
        check("Test 3: width < Screen.WIDTH/2", condition);
        art = new String[]{"A".repeat(Screen.WIDTH/2)};
        checkRejected("Test 3: Art containing columns with width Screen.WIDTH/2 is rejected", art);

        // Test 4: Create a Sprite and validate that the art's width and height match
        art = new String[]{"AB", "ABCDE", "A"};
        Sprite sprite1 = new Sprite(art);
        String[] art1 = sprite1.getArt();
        condition = sprite1.getHeight()==art1.length;
        check("Test 4: height matching the number of rows", condition);
        
        boolean isWidthLong = true; 
        for(String r:sprite1.getArt()){
            if(sprite1.getWidth()!=r.length()){
                isWidthLong=false;
            }
        }
        check("Test 4: Each and every row is exactly width long", isWidthLong);
        condition = sprite1.getWidth()==5;
        check("Test 4: width = longest row", condition);
        
        //Test 5 (Extra Test): Create a Sprite and validate that the art does not contain null rows
        art = new String[]{"A", null};
        checkRejected("Art with null row is rejected", art);

        //Test 6 (Extra Test): Validate if the Offsets x and y are both 0
        condition = sprite.getOffsetX()==0&&sprite.getOffsetY()==0;
        sprite.animateHit();
        check("animateHit() leaves offsets at 0", condition);

    }

    /** Prints PASS or FAIL next to the test's name. */
    private static void check(String testName, boolean passed) {
        System.out.println((passed ? "PASS  " : "FAIL  ") + testName);
    }

    /** Tries to build a sprite from bad art. PASS if the constructor rejects it */
    private static void checkRejected(String testName, String[] badArt) {
        boolean rejected=false;
        try{
            new Sprite(badArt);
        }
        catch(IllegalArgumentException e){
            rejected = true;
        }      
        check(testName, rejected);
        
    }

}