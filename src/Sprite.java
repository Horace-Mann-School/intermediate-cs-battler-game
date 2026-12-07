/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec,
 * Update the UML. x/y become offsetX/offsetY, and moveTo(x, y) probably becomes setOffset(dx, dy). 
 * Calls Screen's render() and pause() for the animateHit()
 */
public class Sprite {
    // TODO (Sprites): instance variables, constructor(s), validators, methods, toString()
    private String[] art;
    private int width;
    private int height;
    private int offsetX;
    private int offsetY;

    public Sprite(String[] art) {
    //check that there is art - that it is not null
    
    if (art == null || art.length == 0) {
        throw new IllegalArgumentException("art can't be empty");
    }
    
    this.art = art;
    this.height = art.length;
    
    int longest = 0;
for (int i = 0; i < art.length; i++) {
    if (art[i] == null) {
    throw new IllegalArgumentException("row can't be empty");
    }
        if (art[i].length() > longest) {
            longest = art[i].length();
     }
}
    this.width = longest;

    if ( height >= Screen.HEIGHT || width >= Screen.WIDTH / 2 ) {
        throw new IllegalArgumentException("sprite is too big");
    }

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

    public void setOffset(int dx, int dy){
    //TODO: movement
    }

    public void animateHit(){
    //TODO: animation
    }
}
