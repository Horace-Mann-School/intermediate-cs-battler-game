/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec,
 * Update the UML. x/y become offsetX/offsetY, and moveTo(x, y) probably becomes setOffset(dx, dy). 
 * Calls Screen's render() and pause() for the animateHit()
 */
public class Sprite {
    // TODO (Sprites): instance variables, constructor(s), validators, methods, toString()
    String [] art;
    int width;
    int height;
    int offsetX;
    int offsetY;
    int dx; //Positions. 
    int dy;

    //String[] getArt(){}
  
    void animateHit(){

    }

    int getWidth(int width) throws Exception{
        if (width + dx > 80){
            throw new Exception("Sprite is not on the screen");
        }
        return width;
    }

    int getHeight(int height) throws Exception{
        if (height + dx > 20){
            throw new Exception("Sprite is not on the screen");
        }
        return height;
    }

    void setOffset(int dx, int dy) throws Exception{ //dx, dy are the positions of the sprite
        if (dx > 80 || dy > 20 || dx < 0 || dx < 0){
            throw new Exception("Sprite is not on the screen!");
        }
        int newX = offsetX + dx;
        int newY = offsetY + dy;
        if (newX > 20 || newY > 80 || newX < 0 || newY < 0){
            throw new Exception ("Sprite will move out of screen!");
        }
    }
      }




