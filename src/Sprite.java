/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec,
 * Update the UML. x/y become offsetX/offsetY, and moveTo(x, y) probably becomes setOffset(dx, dy). 
 * Calls Screen's render() and pause() for the animateHit()
 * 
 * 
 * To do:
 * Run runner and see if it works. 
 * Test validators. 
 * 
 */

public class Sprite {

    private String[] art;
    private int width;
    private int height;
    private int offsetX;
    private int offsetY;
    private Screen screen;

    public Sprite(String[] art) {
        validateArt(art);
        height = art.length;
        width = 0;
        for (int i = 0; i < art.length; i++) {
            if (art[i].length() > width) {
                width = art[i].length();
            }
        }
        validateSize(width, height);
    
        this.art = new String[height];
        for (int i = 0; i < height; i++) {
            String row = art[i];
            while (row.length() < width) {
                row += " ";
            }
            this.art[i] = row;
        }
    }

    // getters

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

    public String toString() {
        return "Sprite " + width + "x" + height + " at offset (" + offsetX + ", " + offsetY + ")";
    }


    public void setOffset(int dx, int dy) {
        validateOffset(dx, dy);
        offsetX = dx;
        offsetY = dy;
    }

    public void setScreen(Screen screen) {
        if (screen == null) {
            throw new IllegalArgumentException("screen can't be null!");
        }
        this.screen = screen;
    }

    public void animateHit() {
        for (int i = 0; i < 6; i++) {
            if (i % 2 == 0) {
                offsetX = 1;     // shake right
            } else {
                offsetX = -1;    // shake left
            }
            if (screen != null) {
                screen.render();
                Screen.pause(60);
            }
        }
        offsetX = 0;
        if (screen != null) {
            screen.render();
        }
    }

    // Validators

    public void validateArt(String[] art) {
        if (art == null) {
            throw new IllegalArgumentException("art can't be null!");
        }
        if (art.length == 0) {
            throw new IllegalArgumentException("art can't have 0 length");
        }
        for (int i = 0; i < art.length; i++) {
            if (art[i] == null) {
                throw new IllegalArgumentException("row " + i + " of the art is null!");
            }
        }
    }

    public void validateSize(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("sprite has 0 height or 0 width");
        }
        if (height >= Screen.HEIGHT) {
            throw new IllegalArgumentException("sprite is too tall for the screen!");
        }
        if (width >= Screen.WIDTH / 2) {
            throw new IllegalArgumentException("sprite is too wide for the screen!");
        }
        //tests the art and sprite match
    }

    public void validateMatch(String art[],int height, int width){
        if (art.length != height) {
        throw new IllegalArgumentException("height does not match!");
    }
        for (int i = 0; i < art.length; i++) {
        if (art[i].length() != width) {
            throw new IllegalArgumentException("width does not match!");
        }
        }
    }

    public void validateOffset(int dx, int dy) {
        if (dx < 0 || dx + width > Screen.WIDTH) {
            throw new IllegalArgumentException("offsetX " + dx + " is off the screen");
        }
        if (dy < 0 || dy + height > Screen.HEIGHT) {
            throw new IllegalArgumentException("offsetY " + dy + " is off the screen");
        }
    }
}