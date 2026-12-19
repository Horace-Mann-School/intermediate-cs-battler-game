public class TestSprite {
    public static void main(String[] args) {

        
        //My code calls validate function in Sprite
        // TODO: Add test code for the Sprite class
        // I added validators as methods under the Sprite class. 
        //For each test, i have 1 appropriate example and 1 innapporiate example. 
        // Test 1: Create a Sprite and validate height and width > 0 
        String[] test = {
            "xxx",
            "xxx"
        };

        Sprite t = new Sprite(test);

        try {
             t.validateSize(3,5);
             System.out.println("OK");
        } catch (IllegalArgumentException i){
            System.out.println("NOT OK");
        }
        try {
            t.validateSize(0,0);
            System.out.println("NOT OK");
        } catch (IllegalArgumentException i){
            System.out.println("OK");
        }

        

        // Test 2: Create a Sprite and validate height < Screen.HEIGHT
        try {
            t.validateSize(3,Screen.HEIGHT - 1);
            System.out.println("OK");
        }
            catch (IllegalArgumentException i){
            System.out.println("NOT OK");
        }

        try {
            t.validateSize(3,Screen.HEIGHT);
            System.out.println("NOT OK");
        }
            catch (IllegalArgumentException i){
            System.out.println("OK");
        }


        // Test 3: Create a Sprite and validate width < Screen.WIDTH / 2 
        try {
            t.validateSize(Screen.WIDTH / 2 - 1, 5);
            System.out.println("OK");
        } catch (IllegalArgumentException i){
            System.out.println("NOT OK");
        }

        try {
            t.validateSize(Screen.WIDTH / 2, 5);
            System.out.println("NOT OK");
        } catch (IllegalArgumentException i){
            System.out.println("OK");
        }

        // Test 4: Create a Sprite and validate that the art's width and height match

        try {
    t.validateMatch(t.getArt(), t.getHeight(), t.getWidth());
        System.out.println("OK");
    } catch (IllegalArgumentException i){
        System.out.println("NOT OK");
    }

    try {
    t.validateMatch(new String[]{"a","b","c"}, t.getHeight(), t.getWidth());
        System.out.println("NOT OK");
    } catch (IllegalArgumentException i){
        System.out.println("OK");
    }
    }
}

// this all works after running
