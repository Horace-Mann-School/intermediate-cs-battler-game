/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec.
 */
public class Sprite {
    private static Screen screen;
    private String[] art;
    private int width;
    private int height;
    private int offsetX;
    private int offsetY;

    public static void setScreen(Screen newScreen) {
        screen = newScreen;
    }

    public Sprite(String[] art) {
        setArt(art);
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

    public String[] getArt() {
        return art;
    }

    public void setOffset(int dx, int dy) {
        this.offsetX = dx;
        this.offsetY = dy;
    }

    public String toString() {
        return String.join("\n", art);
    }

    public void setArt(String[] art) {
        Utility.validateNotNull(art);
        int l = 0;
        for(int i=0; i<art.length; i++) {
            Utility.validateNotNull(art[i]);
            if(art[i].length() > l) {
                l = art[i].length();
            }
        }
        if(l == 0 || l >= Screen.WIDTH / 2 || art.length >= Screen.HEIGHT) {
            throw new IllegalArgumentException();
        }
        this.art = art;
        this.width = l;
        this.height = art.length;
    }

    public void animateHit() {
        int[] shakes = {1, -1, 1, -1, 0};
        for(int i=0; i<shakes.length; i++) {
            move(shakes[i]);
        }
    }

    private void move(int dx) {
        setOffset(dx, 0);
        if(screen != null) {
            screen.render();
            Screen.pause(200);
        }
    }
}
