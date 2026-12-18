/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec.
 */
public class Sprite {
    private String[] art; // the sprite's picture, as an array of strings
    private int width; // the width of the sprite (the length of the longest string in art)
    private int height; // the height of the sprite (the number of strings in art)
    private int offsetX; // the x offset for the sprite's position on the screen
    private int offsetY; // the y offset for the sprite's position on the screen
    private Screen screen;

    public Sprite(String[] art) {
        if (art == null || art.length == 0) {
            throw new IllegalArgumentException("You have to have some art");
        }

        this.art = new String[art.length];
        int longest = 0;
        for (int i = 0; i < art.length; i++) {
           this.art[i] = (art[i] == null) ? "" : art[i];
           longest = Math.max(longest, this.art[i].length());
            }
        
        this.width = longest;
        this.height = art.length;
        
        if (width >= Screen.WIDTH || height >= Screen.HEIGHT) {
            throw new IllegalArgumentException("Sprite is too wide for the screen");
        }

        this.offsetX = 5;
        this.offsetY = 5;
    }

    public String[] getArt() {
        return art;
    }

    public int getWidth() {

        return width;
    }

    public int getHeight() {
    
        return height;
    }

    public int getOffsetX() {
        return offsetX;
    }

    public int getOffsetY() {
        return offsetY;
    }

    public void setOffset(int dx, int dy) {
        this.offsetX = dx;
        this.offsetY = dy;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public void animateHit() {

        if (screen == null) {
            throw new IllegalStateException("Cannot animate hit without a screen");
        }
        if (art == null || art.length == 0) {
            throw new IllegalStateException("Cannot animate hit without art");
        }
        int [] moveX = {-4, 4, -4, 4, 0};
        int [] moveY = {5, -5, 5, -5, 0};
        for (int i = 0; i < moveX.length; i++) {
            setOffset(moveX[i], moveY[i]);
            screen.render();
            Screen.pause(1000);

            
        
        }
        
    }

    @Override
    public String toString() {
        return String.join("\n", art);
    }
}



