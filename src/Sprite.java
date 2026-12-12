/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec.
 */
public class Sprite {
    private String[] art;
    private int width;
    private int height;
    private int offsetX;
    private int offsetY;
    private Screen screen;

    public Sprite(String[] art) {
        this(art, 0, 0, 0, 0);
    }

    public Sprite(String[] art, int width, int height, int offsetX, int offsetY) {
        if (art == null || art.length == 0) {
            throw new IllegalArgumentException("Art cannot be null or empty.");
        }


        for (String line : art) {
            if (line == null) {
                throw new IllegalArgumentException("Art lines cannot be null.");
            }
        }

        int longestLineLength = 0;
        for (String line : art) {
            if (line.length() > longestLineLength) {
                longestLineLength = line.length();
            }
        }

        
        this.width = longestLineLength;
        this.height = art.length;
        this.art = art;
        this.offsetX = offsetX;
        this.offsetY = offsetY;

        validateArt(art);
    }

    private void validateArt(String[] art) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be greater than 0.");
        }

        if(height >= Screen.HEIGHT) {
            throw new IllegalArgumentException("Height cannot exceed screen height");
        }

        if(width >= Screen.WIDTH / 2) {
            throw new IllegalArgumentException("Width cannot exceed half of screen width");
        }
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

    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public void animateHit() {
        if (screen == null) {
            return; 
        }

        int[] movementPatternX = {2, -1, 1, -2}; 
        int[] movementPatternY = {0, 1, -1, 0};
        for (int i = 0; i < movementPatternX.length; i++) {
            offsetX = movementPatternX[i];
            offsetY = movementPatternY[i];
            screen.render();
            Screen.pause(60);
        }

        offsetX = 0;
        offsetY = 0;
        screen.render();
    }
 
    public String toString() {
        return String.join("\n", art);
    }
}
