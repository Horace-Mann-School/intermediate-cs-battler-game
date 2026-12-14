/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec,
 * Update the UML. x/y become offsetX/offsetY, and moveTo(x, y) probably becomes setOffset(dx, dy). 
 * Calls Screen's render() and pause() for the animateHit()
 */
public class Sprite {
    private String[] art; // the sprite's picture, as an array of strings
    private int width; // the width of the sprite (the length of the longest string in art)
    private int height; // the height of the sprite (the number of strings in art)
    private int offsetX; // the x offset for the sprite's position on the screen
    private int offsetY; // the y offset for the sprite's position on the screen

    public Sprite(String[] art) {
        if (art == null || art.length == 0) {
            throw new IllegalArgumentException("You have to have some art");
        }

        this.art = new String[art.length];
        int longest = 0;
        for (int i = 0; i < art.length; i++) {
           this.art[i] = (art[i] == null) ? "" : art[i];
           longest = Math.max(longest, this.art[i].length());
            }
        
        this.width = longest;
        this.height = art.length;
        
        if (width >= Screen.WIDTH || height >= Screen.HEIGHT) {
            throw new IllegalArgumentException("Sprite is too wide for the screen");
        }

        this.offsetX = 5;
        this.offsetY = 5;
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

    public void setOffset(int dx, int dy) {
        this.offsetX = dx;
        this.offsetY = dy;
    }

    public void animateHit() {
        int[] shake = {2, -2, 2, -2, 0};
        for (int dx : shake) {
            setOffset(dx, 0);
            Screen.getCurrent().render();
            Screen.pause(100);
        }
    }

    @Override
    public String toString() {
        return String.join("\n", art);
    }
}



