public class Sprite {
    public static final String[] DEFAULT_SPRITE = {
            ".++***+.",
            ".+***********:", // Pokemon Go Ball; Sofia Cafagna's Ascii Art
            "+****++++*******",
            "+***+++*%%#*+*****",
            ":*****#@-  -@#*****-",
            "#@@@@@@+    =@@@@@@#",
            "      =%:  :#=    ..",
            " .      +**+     .- ",
            "  :.           .:-  ",
            "   :-:..     .:-:   ",
            ":------:"
    };
    // Columns that need to be moved on each frame when the sprite is hit.
    private static final int[] HIT_OFFSETS = { 2, -2, 1, -1 };
    private static final int FRAME_DELAY_MS = 100; // milliseconds between frames

    private String[] art;
    private int width;
    private int height;
    private int offsetX;
    private int offsetY;
    private Screen screen; // the screen that draws the sprite

    // Constructors for the Sprite class
    public Sprite() {
        this(DEFAULT_SPRITE);
    }

    public Sprite(String[] art) {
        Utility.validateNotNull(art);

        int maxWidth = 0;
        for (String row : art) {
            if (row == null) {
                throw new IllegalArgumentException("Sprite art cannot contain a null row.");
            }
            maxWidth = Math.max(maxWidth, row.length());
        }

        if (maxWidth == 0) {
            throw new IllegalArgumentException("Sprite art must have at least one non-empty row.");
        }

        // Sprite has to fit on the screen next to the other fighter
        if (art.length >= Screen.HEIGHT || maxWidth >= Screen.WIDTH / 2) {
            throw new IllegalArgumentException("Sprite art is too big :(");
        }
        // Copying the art along with padding short rows with spaces (art.clone()
        // doesn't take care of padding short rows with spaces)
        this.art = new String[art.length];
        for (int i = 0; i < art.length; i++) {
            this.art[i] = art[i] + " ".repeat(maxWidth - art[i].length());
        }

        this.width = maxWidth;
        this.height = art.length;
        this.offsetX = 0;
        this.offsetY = 0;
    }

    // Getters
    public String[] getArt() {
        return art.clone();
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
    public void setOffset(int dx, int dy) {//private because it is not shown in diagram and is only used internally by the animateHit method
    Utility.validateInRange(dx, -Screen.WIDTH, Screen.WIDTH);// cheking if the dx & dy value in range with screen size
    Utility.validateInRange(dy, -Screen.HEIGHT, Screen.HEIGHT);
    this.offsetX = dx;
     this.offsetY = dy;
    }

    // Setters
    public void setScreen(Screen screen) {
        Utility.validateNotNull(screen);
        this.screen = screen;
    }

    public void animateHit() {
        if (screen != null) {
            for (int offset : HIT_OFFSETS) {
                offsetX = offset; // moving sideways
                offsetY = 0;
                screen.render();
                Screen.pause(FRAME_DELAY_MS);

            }
            offsetX = 0; // Reset offset after animation
            offsetY = 0;
            screen.render();
        }
    }

    public String toString() {
        return String.join("\n", art); // puts a new line between each row of the sprite art
    }
}
