/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec.
 */
public class Sprite {
    // TODO (Sprites): instance variables, constructor(s), validators, methods, toString()

    private String[] art;
    private int width;
    private int height;
    private int offsetX;
    private int offsetY;
    private Screen screen;
    

    public String[] getArt(){
        return this.art;
    }

    public int getWidth(){
        return this.width;
    }

    public int getHeight(){
        return this.height;
    }

    public int getOffsetX(){
        return this.offsetX;
    }

    public int getOffsetY(){
        return this.offsetY;
    }

    public Sprite(String[] art){
        if (art == null || art.length == 0){
            throw new IllegalArgumentException("Sprite cannot be empty");
        }
        if(art[0] == null||art[0].length() == 0){
            throw new IllegalArgumentException("Width of Sprite must be >= 1");
        }
        if (art.length >= Screen.HEIGHT){
            throw new IllegalArgumentException("Height of Sprite is greater than the screen");
        }
        if (art[0].length() >= Screen.WIDTH){
            throw new IllegalArgumentException("Width of Sprite is greater than the screen");
        }
        for (int i = 0; i<art.length;i++){
            if (art[i].length() != art[0].length()){
                throw new IllegalArgumentException("Rows are not equal in width");
            }
        }

        this.art = art;
        this.width = art[0].length();
        this.height = art.length;
        this.offsetX = 0;
        this.offsetY = 0;

        

    }


        public void setScreen(Screen screen) {
        Utility.validateNotNull(screen);
        this.screen = screen;
    }


    public void setOffset(int dx, int dy) {
        this.offsetX = dx;
        this.offsetY = dy;
    }

    public void animateHit() {
        if (screen == null) {
            return;
        }
        for (int i = 0; i < 3; i++) {
            setOffset(2, 0);
            screen.render();
            Screen.pause(100);

            setOffset(0, 0);
            screen.render();
            Screen.pause(100);
        }
    }
    
    public String toString() {
        return String.join("\n", art);
    }    



    }

