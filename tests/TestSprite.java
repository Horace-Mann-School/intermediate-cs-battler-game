public class TestSprite {
    public static void main(String[] args) {
        // TODO: Add test code for the Sprite class
        Sprite newSprite = new Sprite();

        if (newSprite.getWidth() > 0 && newSprite.getHeight() > 0) {
            System.out.println("You have Entered a Valid Height and Width");
        } else {
            System.out.println("You have given your newSprite an invalid height or width");
        }
        if(newSprite.getHeight() < Screen.HEIGHT) {
            System.out.println("You have entered a valid sprite");
        } else if(newSprite.getHeight() > Screen.HEIGHT) {
            System.out.println("This sprite is too big :(");
        }

        if(newSprite.getWidth() < (Screen.WIDTH)/2) {
            System.out.println("You have entered a valid sprite.");
        } else {
            System.out.println("This sprite is too big :(");
        }

        String[] newSpriteArt = {
            "THIS IS A TEST RUN",
            "(º___º)"
        };

        Sprite spriteTest = new Sprite(newSpriteArt);

        if(spriteTest.getWidth() == 18 && spriteTest.getHeight() == 2) {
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
            System.out.println("Null are was rejected.");
        } else {
            System.out.println("Null art was accepted");
        }

        //Empty Art Validator (Edge Case)
        boolean emptyArt = false;
        try{String[] emptyArt = {}; 
            Sprite emptySprite = new Sprite(emptyArt); 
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
