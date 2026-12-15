/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec,
 * Update the UML. x/y become offsetX/offsetY, and moveTo(x, y) probably becomes setOffset(dx, dy). 
 * Calls Screen's render() and pause() for the animateHit()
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

    public void animateFaint() {
        String[] picture = art;
        for(int i=0; i<3; i++) {
            art = new String[0];
            redraw();
            art = picture;
            redraw();
        }
    }

    private void move(int dx) {
        setOffset(dx, 0);
        redraw();
    }

    private void redraw() {
        if(screen != null) {
            screen.render();
            Screen.pause(200);
        }
    }
}
