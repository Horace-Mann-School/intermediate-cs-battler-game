public class TestSprite {
    public static void main(String[] args) {


        String[] art = {
                "  (o_o)  ",
                "  <)   )╯",
                "  /   >  "
        };

        Sprite tester1 = new Sprite(art);
        check("Test 1: Check if height and width are greater than zero", tester1.getWidth() > 0 && tester1.getHeight() > 0);

        // Test 2: Create a Sprite and validate height < Screen.HEIGHT
        String[] art2 = {
                "  abcde  ",
                "  hijklmn",
                "  opqrs",
                "  tuvwx",
                "  yz"
        };
        Sprite tester2 = new Sprite(art2);
        check("Test 2: Check if height is less than Screen.HEIGHT", tester2.getHeight() < Screen.HEIGHT);

        // Test 3: Create a Sprite and validate width < Screen.WIDTH / 2

        String[] art3 = {
                "  abcdefghijklmn",
                "  opqrstuv",
                "  wxyz",
                "  1234567890"
        };
        Sprite tester3 = new Sprite(art3);
        check("Test 3: Check if width is less than Screen.WIDTH / 2", tester3.getWidth() < Screen.WIDTH / 2);

        // Test 4: Create a Sprite and validate that the art's width and height match
        String[] art4 = {
                "  abcde  ",
                "  fghijklmnopqrs  ",
                "  tuvwxyz  "
        };

        Sprite tester4 = new Sprite(art4);
        int LongestRow = 0;
        for (String row : art4) {
            if (row.length() > LongestRow) {
                LongestRow = row.length();
            }
        }
        check("Test 4: Check that the art's width and height match", tester4.getWidth() == LongestRow && tester4.getHeight() == art4.length);
    }

    private static void check(String description, boolean passed) {
        System.out.println(description + " - " + (passed ? "PASSED" : "FAILED"));
    }
}
