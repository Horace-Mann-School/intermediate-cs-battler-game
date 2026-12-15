public class TestSprite {
    public static void main(String[] args) {
        Sprite sprite = new Sprite(CharacterDex.ALL_SPRITES[0]);

        // Test 1: Create a Sprite and validate height and width > 0 
        check("Test 1", sprite.getHeight() > 0 && sprite.getWidth() > 0);

        // Test 2: Create a Sprite and validate height < Screen.HEIGHT
        check("Test 2", sprite.getHeight() < Screen.HEIGHT);

        // Test 3: Create a Sprite and validate width < Screen.WIDTH / 2 
        check("Test 3", sprite.getWidth() < Screen.WIDTH / 2);

        // Test 4: Create a Sprite and validate that the art's width and height match
        check("Test 4", sprite.getWidth() == 8 && sprite.getHeight() == 6);
    }
    /** Prints PASS or FAIL next to the test's name. */
    private static void check(String testName, boolean passed) {
        System.out.println((passed ? "PASS  " : "FAIL  ") + testName);
     }
}
