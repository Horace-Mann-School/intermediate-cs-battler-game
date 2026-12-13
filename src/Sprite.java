/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec,
 * Update the UML. x/y become offsetX/offsetY, and moveTo(x, y) probably becomes
 * setOffset(dx, dy).
 * Calls Screen's render() and pause() for the animateHit()
 */
public class Sprite {
    // TODO (Sprites): instance variables, constructor(s), validators, methods,
    // toString()
    private String[] art;
    private int width;
    private int height;
    private int offsetX;
    private int offsetY;
    private Screen screen;

    public Sprite(String[] art) {
        if (art == null || art.length == 0) {
            throw new IllegalArgumentException("Sprite can't be empty");
        }
        if (art[0] == null || art[0].length() == 0) {
            throw new IllegalArgumentException("Sprite width must ≥ 1");
        }
        if (art.length >= Screen.HEIGHT) {
            throw new IllegalArgumentException("Sprite is taller than the screen");
        }
        if (art[0].length() >= Screen.WIDTH) {
            throw new IllegalArgumentException("Sprite is wider than the screen");
        }
        for (int i = 0; i < art.length; i++) {
            if (art[i].length() != art[0].length()) {
                throw new IllegalArgumentException("All rows should be equal in width");
            }
        }

        this.art = art;
        this.width = art[0].length();
        this.height = art.length;
        this.offsetX = 0;
        this.offsetY = 0;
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

    public void setOffset(int OSX, int OFY) {
        this.offsetX = OSX;
        this.offsetY = OFY;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public void animateHit() {
        if (screen == null) {
            return;
        }

        for (int i = 0; i < 1; i++) {
            setOffset(2, 0);
            screen.render();
            Screen.pause(80 * i + 40);
        }

        for (int i = 0; i < 1; i++) {
            setOffset(-2, 0);
            screen.render();
            Screen.pause(80 * i + 80);
        }

        setOffset(0, 0);
        screen.render();
    }

    public int getOffsetX() {
        return offsetX;
    }

    public int getOffsetY() {
        return offsetY;
    }

    public String toString() {
        return String.join(System.lineSeparator(), art);
    }

}
