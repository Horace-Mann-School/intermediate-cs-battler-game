public class TestSprite {
    public static void main(String[] args) {
        //TEST CASE
        String[] newSpriteArt = {
            "1234",
            "4321"
        };
        Sprite newSprite = new Sprite(newSpriteArt);
        
        //Test 1: Create a Sprite and Validate Height and Width > 0   
        check("Test 1: Check if height and width are greater than zero", newSprite.getWidth() > 0 && newSprite.getHeight() > 0);

        //Test 2: Create a Sprite and Validate Height < Screen.HEIGHT
        check("Test 2: Check if the Sprite height is less than screen height", newSprite.getHeight() < Screen.HEIGHT);
        String[] tooTallArt = new String[Screen.HEIGHT];
        for(int i = 0; i < tooTallArt.length; i++) {
            tooTallArt[i] = "$";
        }
        checkThrowsException("Test 2: Art Screen.HEIGHT rows tall is rejected", tooTallArt);
        
        //Test 3: Create a Sprite and Validate Width < Screen.WIDTH / 2
        check("Test 3: Validate Width is less than Screen.WIDTH / 2", newSprite.getWidth() < (Screen.WIDTH)/2);
        String tooWideArt = "-".repeat(Screen.WIDTH/2); //One row with 40 characters width "------------...-"
        String[] tooWideArtArray = {tooWideArt};
        checkThrowsException("Test 3: Art Screen.WIDTH/2 columns wide is rejected", tooWideArtArray);

        //Test 4: Create a Sprite and Validate that the art's width and height match
        String[] unmatchedArt = {
            "--",
            "-----",
            "-"
        };
        Sprite unmatchedSprite = new Sprite(unmatchedArt);
        String[] art = unmatchedSprite.getArt();
        check("Test 4: Checking if height matches number of rows", unmatchedSprite.getHeight() == art.length);

        boolean allRowsMatched = true;
        for(String row : art) {
            if(row.length() != unmatchedSprite.getWidth()) {
                allRowsMatched = false;
            }
        }        
        check("Test 4: Every row is of the exact same width", allRowsMatched);

        //Null Art Validator (Edge Case)
        checkThrowsException("Checking if Art is Null", null);

        //Empty Art Validator (Edge Case)
        checkThrowsException("Checking if ASCII art is empty", new String[]{});
    
        //Null Row Validator (Edge Case)
        checkThrowsException("Checking if art has null row", new String[]{null, "-"});

        //Zero width art validator (Edge Case)
        checkThrowsException("Checking if art has no width", new String[]{"", ""});
        //see if i need to write more test cases
        //changing default art; remove default art and set it to be one of the original characters
        //Encapsulation (Edge Case): changing the original or returned array does not change the sprite
        //Screen and Animation (Edge Case)
        //Default Sprite (Edge Case): a Character with no art gets the CharacterDex placeholder
    }
    //Print PASS or FAIL next to the test's name
    private static void check(String testName, boolean passed) {
        System.out.println((passed ? "PASS " : "FAIL ") + testName);
    }

    //PASS if the constructor throws an IllegalArgumentException, FAIL otherwise
    private static void checkThrowsException(String testName, String[] art) {
        boolean thrownException = false;
        try {
            new Sprite(art);   
        } catch (IllegalArgumentException e) {
            thrownException = true;
        }
        check(testName, thrownException);
    }
}
