public class TestSprite {
    public static void main(String[] args) {
        // TODO: Add test code for the Sprite class

        // Test 1: Create a Sprite and validate height and width > 0 
        String[] test = {
            "xxx",
            "xxx"
        };
        Sprite t = new Sprite(test);
        t.validateSize(3,5);
        t.validateSize(0,0);

        // Test 2: Create a Sprite and validate height < Screen.HEIGHT
        t.validateSize(3,5);
        t.validateSize(3,Screen.HEIGHT);//shouldn't work

        // Test 3: Create a Sprite and validate width < Screen.WIDTH / 2 
        t.validateSize(9,5);
        t.validateSize(30,5);

        // Test 4: Create a Sprite and validate that the art's width and height match
        
    }
}
