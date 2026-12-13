/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec,
 * Update the UML. x/y become offsetX/offsetY, and moveTo(x, y) probably becomes setOffset(dx, dy). 
 * Calls Screen's render() and pause() for the animateHit()
 */
public class Sprite {

    // fields:
        private String[] art;
        private int width;
        private int height;
        private int offsetX;
        private int offsetY;
        private Screen added_screen; // screen class says to do this


    // constructor assigns the original variables  to stuff

    public Sprite(String[] art) {
        if (art==null || art.length==0) //makes sure its not empty 
    {
        throw new IllegalArgumentException("You actually new art with stuff in it"); // says this if its empty
    }

    this.art = art;
    this.height = art.length;
    this.width = 0; //for now
    this.offsetX = 0;
    this.offsetY = 0;

    for (int i=0;i<art.length;i++) {
        if (art[i] == null) {
            throw new IllegalArgumentException("You actually new art with stuff in it"); // says this if its empty
        }
        if (art[i].length() > width) {
            width = art[i].length();
                }
    }
 }

        
    

    // methods: (the get methods first)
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
    //setting methods
    public void setOffset(int dx, int dy) {
        this.offsetX = dx;
        this.offsetY = dy;
    }

    public void setScreen(Screen screen) {
        this.added_screen = screen;
    }

    public void animateHit() {
        if (added_screen == null) {
            return;
        }
        String[] old_art = art;
        int old_width = width; // so the animation doesn't mess everything up
        int old_height = height;
        int old_offsetX = offsetX;
        int old_offsetY = offsetY;
        art = turn_sideways(art);
        int switcher = width;
        width = height;
        height = switcher;
        int x=0;
        int y=0;
        int velX = 2; // velocity of animation
        int velY = 1;

        long starting_time = System.nanoTime(); // takes the dx in time instead of just starting from 0
        long time_of_animation = 3_000_000_000L; // I used long bc double doesn't have enough storage for big numbers

        // actual animation part :D

        while (System.nanoTime() - starting_time < time_of_animation) // while time diff < 3 secs {
        {
            x+=velX;
            y+=velY;

            if (x<=-40 || x>=40) // so it doesn't go too far away
            {
                velX*=-1; // turns around
            }

            if (y<=-8 || y>=8) {
                velY*=-1;
            }

            offsetX = old_offsetX + x;
            offsetY = old_offsetY + y;

            added_screen.render();
            Screen.pause(50); // relaxes for 50 milli seconds
        }

        art = old_art;
        width = old_width;
        height = old_height;
        offsetX = old_offsetX;
        offsetY = old_offsetY;
    }

    private String[] turn_sideways(String[] sprite) {
        String[] rotated_art = new String[width];

        for (int col = 0; col < width; col++) {
            StringBuilder new_row = new StringBuilder();

            for (int row = height - 1; row >= 0; row--) {
                char character;
                if (col < sprite[row].length()) {
                    character = sprite[row].charAt(col);
                } else {
                    character = ' ';
                }
                new_row.append(character);
            }

            rotated_art[col] = new_row.toString(); // converts it back
        }

        return rotated_art;
    }

    

    
    
}
