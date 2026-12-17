
public class TestSprite {
    public static void main(String[] args) {

        String[] art = {
            "  O  ",
            " /|\\ ",
            " / \\ "
        };

        Sprite sprite = new Sprite(art);

        //the guy has to exist
        if (sprite.getWidth() <= 0 || sprite.getHeight() <= 0) {
            System.out.println("Sprite doesn't exist");

        //too tall
        } else if (sprite.getHeight() >= Screen.HEIGHT) {
            System.out.println("Sprite is too tall");

        //too fat
        } else if (sprite.getWidth() >= Screen.WIDTH / 2) {
            System.out.println("Sprite is too fat");

        //makes sure the height matches the real height
        } else if (sprite.getWidth() != art[0].length() ||
                   sprite.getHeight() != art.length) {
            System.out.println("the get methods are wrong");

        } else { //test offsets
            sprite.setOffset(5, -3); // the offset x must be 5 and y must be -3

            if (sprite.getOffsetX() != 5 || sprite.getOffsetY() != -3) {
                System.out.println("get offset is wrong");
            } else {
                System.out.println("congradulations you passed all the tests unless I messed something up");
            }
        }
    }
}
