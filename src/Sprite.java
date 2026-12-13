/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec,
 * Update the UML. x/y become offsetX/offsetY, and moveTo(x, y) probably becomes setOffset(dx, dy). 
 * Calls Screen's render() and pause() for the animateHit()
 */
public class Sprite {
    // TODO (Sprites): instance variables, constructor(s), validators, methods, toString()
        private final String[] art;
        private  int offsetX;
        private  int offsetY;
        private  Screen screen;
    
        public Sprite(String[] art) {
            Utility.validateNotNull(art); //found to use the Utility class to validate the art array is not null from README.md
    
            if (art.length == 0) {
                throw new IllegalArgumentException("A sprite needs at least one row.");
            }
    
            for (String row : art) {
                Utility.validateNotNull(row); //checks each row in the art array to ensure they are not null
            }
    
            this.art = art; //sets art to the provided art array
        }
        public String[] getArt() {
            return art;
        }
    
        public int getWidth() { 
            int width = 0;
    
            for (String row : art) {
                if (row.length() > width) { //checks each row in the art array to find the longest row and sets width to that length
                    width = row.length();
                }
            }
    
            return width;
        }
    
        public int getHeight() { //height is the number of rows in the art array, therefre the length of the art array
            return art.length;
        }
    
        public int getOffsetX() { //returns the current x offset of the sprite
            return offsetX;
        }
    
        public int getOffsetY() { //returns the current y offset of the sprite
            return offsetY;
        }
    
        public void setOffset(int dx, int dy) { //sets the x and y offsets of the sprite to the provided values
            offsetX = dx;
            offsetY = dy;
        }
    
        public void setScreen(Screen screen) { //sets the screen that the sprite is on to the provided screen
            Utility.validateNotNull(screen);
            this.screen = screen;
        }
        public void animateHit() {
            if (screen == null) {
                throw new IllegalStateException("No sprite in screen"); //checks if the sprite is on a screen, if not throws an exception
            }
    
            int originalOffsetX = offsetX; //stores the original x and y offsets of the sprite before moving it
            int originalOffsetY = offsetY; 
    
            
            setOffset(originalOffsetX + 1, originalOffsetY + 1); //moves the sprite down and to the right by 1 unit
            screen.render();
            Screen.pause(100);
    
            
            setOffset(originalOffsetX, originalOffsetY); //moves the sprite back to its original position
            screen.render();
            Screen.pause(100);
        }
}





