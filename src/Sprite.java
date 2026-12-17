/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec,
 * Update the UML. x/y become offsetX/offsetY, and moveTo(x, y) probably becomes setOffset(dx, dy). 
 * Calls Screen's render() and pause() for the animateHit()
 */
public class Sprite {
    // TODO (Sprites): instance variables, constructor(s), validators, methods, toString()
    

    private int width;
    private int height;
    private int offsetX;
    private int offsetY;
    private String[] art;

    public String[] getArt() {
        return art;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setOffset(int dx, int dy) {
        this.offsetX += dx;
        this.offsetY += dy;
    }

    public void animateHit() {
       for (int i = 0; i < 5; i++) {
           setOffset(2, 0);
           setOffset(-2, 0);
       }
       
    }

    public Sprite(String[] art) {
        this.art = art;
        this.height = art.length;
        this.width = art[0].length();
        this.offsetX = 0;
        this.offsetY = 0;
        }
    }



  

