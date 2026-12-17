/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec.
 */
public class Sprite {

    private static int shake_times = 3;
    private static int shake_distance = 3;
    private static int shake_delay = 100;

    private String[]art;
    private int width;
    private int height;
    private int offsetX;
    private int offsetY;
    private Screen screen;

public String[] getArt(){
   return art;
}

public int getWidth(){
   return width;
}

public int getHeight(){
    return height;
}

public int getOffsetX(){
    return offsetX;
}

public int getOffsetY(){
    return offsetY;
}

public void setScreen( Screen screen){
    this.screen = screen;
}

public void setOffset( int x, int y){
    this.offsetX = x;
    this.offsetY = y;

}

public Sprite(String[] art){
    this.art = art;
    this.height = art.length;

    for(int i = 0; i < art.length; i++){
        if(art[i].length () > width){
            this.width = art[i].length();
        }
    }

    this.offsetX = 0;
    this.offsetY = 0;
}

public void animateHit(){
    if (screen != null){
        for(int i = 0; i < shake_times; i++){
            setOffset(shake_distance, 0);
            screen.render();
            Screen.pause(shake_delay);

            setOffset(-shake_distance, 0);
            screen.render();
            Screen.pause(shake_delay);
    }
    setOffset(0,0);
    screen.render();
    }

}




    
}