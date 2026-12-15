/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec.
 */
public class Sprite {
    public static final String[] DEFAULT_SPRITE = {
              ".++***+.",      
            ".+***********:", //Pokemon Go Ball; Sofia Cafagna's Ascii Art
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
    //Columns that need to be moved on each frame when the sprite is hit.
    private static final int[] HIT_OFFSETS = { 2, -2, 1, -1 };
    private static final int FRAME_DELAY_MS = 100; // milliseconds between frames

    private String[] art;
    private int width; 
    private int height;
    private int offsetX;
    private int offsetY;
    private Screen screen; //Create screen object
    
    //Constructors for the Sprite class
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

        this.art = art.clone();
        this.width = maxWidth;
        this.height = art.length;
        this.offsetX = 0;
        this.offsetY = 0;
        }

    //Getters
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

   //Setters
   public void setScreen(Screen screen) {
       this.screen = screen;
   }

   public void setOffset(int dx, int dy) {
       this.offsetX = dx;
       this.offsetY = dy;
   }
       


   public void animateHit() {
    if (screen == null) {
        throw new IllegalStateException("Screen is not set up for this sprite.");
    }
    for (int offset : HIT_OFFSETS) {
        setOffset(offset, 0);
        screen.render();
        screen.pause(FRAME_DELAY_MS);

    }
    setOffset(0, 0); // Reset offset after animation

   }
   public String toString() {
    return String.join("\n", art); //puts a new line between each row of the sprite art
    
   }
}

