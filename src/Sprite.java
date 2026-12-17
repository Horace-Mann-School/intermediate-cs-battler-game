/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec,
 * Update the UML. x/y become offsetX/offsetY, and moveTo(x, y) probably becomes setOffset(dx, dy). 
 * Calls Screen's render() and pause() for the animateHit()
 * 
 * 
 * To do:
 * Run runner and see if it works. 
 * Test validators. 
 * 
 */
public class Sprite {
    // TODO (Sprites): instance variables, constructor(s), validators, methods, toString()
    String [] art;
   int width;
    int height;
    int offsetX;
    int offsetY;
    double speed = .1;
    Screen screen;

    Sprite(String [] art){
        height = art.length;
        width = art[0].length();
        validateArt(art);
    }

    void setScreen(Screen screen){
        this.screen = screen;
    }

    String[] getArt(){
        return art;
    }
  
    void animateHit(){
        for (int i = 0; i <= 6; i++){
            offsetX += speed;
            if (offsetX >= 1 || offsetX <= 0){
                speed = -speed;
            }
            screen.render();
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    int getOffsetX(){
        return offsetX;
    }

    int getOffsetY(){
        return offsetY;
    }

    void setOffset(int dx, int dy){
        this.offsetX = dx;
        this.offsetY = dy;
    }

    void validateOffset(int dx, int dy){
    if (dx < 0 || dx + width > Screen.WIDTH) {
        throw new IllegalArgumentException("offsetX " + dx + " is off the screen");
    }
    if (dy < 0 || dy + height > Screen.HEIGHT) {
        throw new IllegalArgumentException("offsetY " + dy + " is off the screen");
    }
    }

    void validateArt(String [] art){
        if (art == null){
        throw new IllegalArgumentException("art can't be null!");
    }
    }

    void validateSprite(Sprite sprite){
        if (sprite == null){
            throw new IllegalArgumentException("art can't be null!");
        }
    }

      }