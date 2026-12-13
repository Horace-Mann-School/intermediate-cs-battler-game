public class TestSprite {
    public static void main(String[] args) {
        // Test1();
        // Test2();
        // Test3();
        // Test4();
    }

    public static void Test1() {
        Sprite testSprite = new Sprite(new String[] { "101", "010" });

        if (testSprite.getWidth() > 0 && testSprite.getHeight() > 0) {
            System.out.println("PASSED TEST 1");
        } else {
            System.out.println("FAILED TEST 1");
        }
    }

    public static void Test2() {
        String[] art = new String[Screen.HEIGHT];

        if (art.length >= Screen.HEIGHT) {
            System.out.println("FAILED TEST 2");
        } else {
            System.out.println("PASSED TEST 2");
        }

    }

    public static void Test3() {
        String art = "";

        if (art.length() >= Screen.WIDTH) {
            System.out.println("PASSED TEST 3");
        } else {
            System.out.println("FAILED TEST 3");
        }
    }

    public static void Test4() {
        String[] art = { "101", "010" };

        for (int i = 1; i < art.length; i++) {
            if (art[i].length() == art[i - 1].length()) {
                System.out.println("PASSED TEST 4");
            } else {
                System.out.println("FAILED TEST 4");
            }
        }
    }
}
