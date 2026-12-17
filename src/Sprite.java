//The ASCII art picture of a character. The screen draws it and animateHit() shakes it when its character is hit. 
public class Sprite {
    private static final int[] HIT_OFFSET = { 3, -4, 2, 1 };// offsets for the sprite when it is hit
    private static final int DELAY_FRAME = 100; // milliseconds to pause between frames of the hit animation
    private int offsetX;
    private int offsetY;
    private int width = 0;
    private int height;
    private String[] art;
    private Screen screen;


    public Sprite(String[] art) {
        Utility.validateNotNull(art);
        if (art.length == 0) {// checking if art length is 0
            throw new IllegalArgumentException("Art cannot be empty.");// if art is zero give error
        } // a validation
        this.height = art.length;// setting the height of the sprite to the number of lines in the art
        for (String line : art) {
            Utility.validateNotNull((Object) line);// Object bc throws error when line object is null
            if (line.length() > this.width) {// array of strings; going through and only changing if its greater than the current width in the array
                this.width = line.length();
            }
        }
        if (this.width == 0) {
            throw new IllegalArgumentException("Art cannot be empty.");
        }
        if (this.height >= Screen.HEIGHT || this.width >= Screen.WIDTH / 2) { // the sprite should fit into the screen, this is checking if it does
            throw new IllegalArgumentException("Art is too large for the screen.");
        }
        this.art = new String[height];// copying art into the sprite's art array
        for (int i = 0; i < height; i++) {
            this.art[i] = art[i] + " ".repeat(width - art[i].length());// padding the lines with spaces to make them all the same length
        }
        this.offsetX = 0;
        this.offsetY = 0;
    }

    public String[] getArt() {
        return art.clone();// returning a copy of the art array to prevent external modification
    }

    public int getOffsetY() {
        return offsetY;
    }

    public int getOffsetX() {
        return offsetX;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setScreen(Screen screen) {
        Utility.validateNotNull(screen);// is screen null or not
        this.screen = screen;// solving screen item
    }

    public void setOffset(int dx, int dy) {//private because it is not shown in diagram and is only used internally by the animateHit method
        Utility.validateInRange(dx, -Screen.WIDTH, Screen.WIDTH);// cheking if the dx & dy value in range with screen size
        Utility.validateInRange(dy, -Screen.HEIGHT, Screen.HEIGHT);
        this.offsetX = dx;
        this.offsetY = dy;
    }

    public void animateHit() {// switching up x and y values
        if (screen != null) {//only draw when a screen is connected
            for (int i = 0; i < HIT_OFFSET.length; i++) {
                setOffset(HIT_OFFSET[i], HIT_OFFSET[i]);
                screen.render();
                Screen.pause(DELAY_FRAME);
            }
            setOffset(0, 0);
            screen.render();
        }
    }

    public String toString() {// overriding the toString method to return the art as a string, one row per line
        return String.join("\n", art);
    }
}