public class TestSprite {
    public static void main(String[] args) {
        //TEST CASE
        String[] newSpriteArt = {
            "1234",
            "4321"
        };

        //Test 1: Create a Sprite and Validate Height and Wdith > 0   
        Sprite newSprite = new Sprite(newSpriteArt);
        if (newSprite.getWidth() > 0 && newSprite.getHeight() > 0) {
            System.out.println("You have Entered a Valid Height and Width");
        } else {
            System.out.println("You have given your newSprite an invalid height or width");
        }

        //Test 2: Create a Sprite and Validate Height < Screen.HEIGHT
        if(newSprite.getHeight() < Screen.HEIGHT) {
            System.out.println("You have entered a valid sprite");
        } else {
            System.out.println("This sprite is too big :(");
        }

        //Test 3: Create a Sprite and Validate Width < Screen.WIDTH / 2
        if(newSprite.getWidth() < (Screen.WIDTH)/2) {
            System.out.println("You have entered a valid sprite.");
        } else {
            System.out.println("This sprite is too big :(");
        }

        //Test 4: Create a Sprite and Validate that the art's width and height match
        if(newSprite.getWidth() == 18 && newSprite.getHeight() == 2) {
            System.out.println("Your spriteTestArt length and width matches your array!");
        } else {
            System.out.println("Your spriteTestAre array's width and height do not match their fields :(");
        }
        

        //Null Art Validator (Edge Case)
        boolean artRejection = false;
        try{Sprite nullSprite = new Sprite(null); }
        catch (IllegalArgumentException e) { 
            artRejection = true;
        }
        if(artRejection) {
            System.out.println("Null art was rejected.");
        } else {
            System.out.println("Null art was accepted");
        }

        //Empty Art Validator (Edge Case)
        boolean emptyArt = false;
        try{String[] emptyArtAscii = {}; 
            Sprite emptySprite = new Sprite(emptyArtAscii); 
        } catch (IllegalArgumentException e) {
            emptyArt = true;
        }
        if(emptyArt) {
            System.out.println("Empty ascii art was rejected");
        } else {
            System.out.println("Empty Ascii Art was Accepted");
        }

        //Null Row Validator (Edge Case)
        boolean nullRow = false;
        try{String[] nullrowArt = {
            "$$$",
            null,
            "$$"
        }; 
        Sprite nullRowSprite = new Sprite(nullrowArt);}
        catch(IllegalArgumentException e) {
        nullRow = true;
        }
        if(nullRow) {
        System.out.println("Your art with a null row was rejected.");
        } else {
        System.out.println("Your art with a null row was accepted");
        }

        //Zero Width Art Validator (Edge Case)
        boolean zeroWidth = false;
        try {
            String[] zeroWidthArt = {
                "",
                ""
            };
            Sprite zeroWidthSprite = new Sprite(zeroWidthArt);
        } catch(IllegalArgumentException e) {
            zeroWidth = true;
        }
        if(zeroWidth) {
            System.out.println("Your art with zero width was rejected");
        } else {
            System.out.println("Your art width zero width was accepted.");
        }
    }
}
