public class TestSprite {
    public static void main(String[] args) {
        // TODO: Add test code for the Sprite class
       //test 1, i just put it in the wrong spot
        Sprite sprite1 = new Sprite(CharacterDex.ALL_SPRITES[0]); 
        if (sprite1.getHeight() > 0 && sprite1.getWidth() > 0) {
            System.out.println("Test 1 passed");
        } else {
            System.out.println("Test 1 failed");
        }


        // Test 1: Create a Sprite and validate height and width > 0 

        // Test 2: Create a Sprite and validate height < Screen.HEIGHT
        Sprite sprite2 = new Sprite(CharacterDex.ALL_SPRITES[1]);

        if (sprite2.getHeight() < Screen.HEIGHT) {
            System.out.println("Test 2 passed");
        } else {
            System.out.println("Test 2 failed");
        }
        // Test 3: Create a Sprite and validate width < Screen.WIDTH / 2 
        Sprite sprite3 = new Sprite(CharacterDex.ALL_SPRITES[2]);

        if (sprite3.getWidth() < Screen.WIDTH / 2) {
            System.out.println("Test 3 passed");
        } else {
            System.out.println("Test 3 failed");
        }
        String[] art = {
           "12344567",
        };

        Sprite sprite4 = new Sprite(art);

        if (sprite4.getWidth() == 7 && sprite4.getHeight() == 1) {
            System.out.println("Test 4 passed");
        } else {
            System.out.println("Test 4 failed");
        }
    }
        // Test 4: Create a Sprite and validate that the art's width and height match
    }

