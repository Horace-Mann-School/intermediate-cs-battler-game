/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec,
 * Update the UML. x/y become offsetX/offsetY, and moveTo(x, y) probably becomes setOffset(dx, dy). 
 * Calls Screen's render() and pause() for the animateHit()
 */

import java.util.Random;

public class Sprite {

    public static final String[] DEFAULT_ART = {
        ".^-----^.",
        "| o x o |",
        " '-----'"
    };

    private String[] art;
    private int width;
    private int height;
    private int offsetX;
    private int offsetY;
    private Screen screen;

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

    public Sprite (String[] art) {
        Utility.validateNotNull(art);
        if (art.length == 0) {
            throw new IllegalArgumentException("Sprite art cannot be empty");
        } //ensures that the length cannot be <= 0
        String[] art2 = new String[art.length];
        for (int i = 0; i < art.length; i++) {
            art2[i] = art[i];
        }
        this.art = art2; // makes a copy of array so any outside changes to code can't change the Sprite
        this.height = art.length; // sets the height of the sprite = to the length
        this.width = 0;
        for (String line : art) {
            if (line == null) {
                throw new IllegalArgumentException("Sprite art cannot contain null lines");
            } // ensures that no line is null
            if (line.length() > this.width) {
                this.width = line.length();
            } // ensures that the width is the maximum length of any line
        }
        if (width <= 0) {
            throw new IllegalArgumentException("Sprite art must have at least one character");
        } // ensures the width cannot be <= 0
        if (width >= Screen.WIDTH/2) {
            throw new IllegalArgumentException("Sprite art cannot be wider than half the screen width");
        } // ensures sprite isn't too wide
        if (height >= Screen.HEIGHT) {
            throw new IllegalArgumentException("Sprite art cannot be taller than the screen height");
        } // ensures sprite isn't too tall
    }

    public void setOffset(int dx, int dy) {
        offsetX = dx;
        offsetY = dy;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public void animateHit(){
        if (screen == null) {
            return;
        }
        Random rand = new Random();
        for (int i = 0; i < 8; i++){
            int n = rand.nextInt(5) - 2;
            offsetX = n;
            screen.render();
            Screen.pause(50);
        }
        offsetX = 0;
        screen.render();
    }

    @Override
    public String toString() {
        String result = "";
        for (String line : art) {
            result += line + "\n";
        }
        return result;
    }
}
