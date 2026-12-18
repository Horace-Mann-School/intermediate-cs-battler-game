/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec,
 * Update the UML. x/y become offsetX/offsetY, and moveTo(x, y) probably becomes setOffset(dx, dy). 
 * Calls Screen's render() and pause() for the animateHit()
 */
public class Sprite {
    private Screen screen;
    private String[] art;
    private int width;
    private int height;
    private int offSetX;
    private int offSetY;

    public Sprite(String[] art) {
        this.art = art;
        this.height = art.length;
        this.width = art[0].length();

    }

    public int getWidth() {
        return width;
    }
    public int getHeight(){
        return height;
    }
    public int getOffsetX() {
        return offSetX;
    }
    public int getOffsetY(){
        return offSetY;
    }
    public String[] getArt() {
        return art;
    }

    public void animateHit() {
        offSetX = -2;
        screen.render();
        screen.pause(10);
        offSetX = 0;
        screen.render();
        screen.pause(10);
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }
    
}
