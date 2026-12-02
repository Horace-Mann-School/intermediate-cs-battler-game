public class Enemy {
    private String ename;
    private int ehealth;
    private boolean eisAlive;
    private double eheight;
    private int elevel;
    private String etype;
    private int eattack;
    private boolean eisLegendary;
    private int espeed;

 // Constructor
    public Enemy(String name, int health,
            double height, int level, String type, int attack, boolean isLegendary, int speed) {
        this.ename = name;
        this.ehealth = health;
        this.eheight = height;
        this.eisAlive = true;
        this.elevel = level;
        this.etype = type;
        this.eattack = attack;
        this.eisLegendary = isLegendary;
        this.espeed = speed;
    }

      //accesores: these accessors return the enemy's private instance variables
    public int getAttack() {
        return eattack;
    }
    public int getHealth() {
        return ehealth;
    }
    public double getHeight() {
        return eheight;
    }
    public int getLevel() {
        return elevel;
    }
    public String getName() {
        return ename;
    }
    public String getType() {
        return etype;
    }
    public boolean getisAlive() {
        return eisAlive;
    }
    public boolean getisLegendary() {
        return eisLegendary;
    }
    public int getSpeed() {
        return espeed;
    }

     // checks that a # is not negative before it is assigned
    private void validateNonNegative(int num){
        if(num<0) {
            throw new IllegalArgumentException("number cannot be negative : " + num);
        }
    }
// checks that a String is not null
    private void validateNotNull(String x){
        if(x == " " || x == null || x == "") {
            throw new IllegalArgumentException("string cannot be null : " + x);
        }
    }

    public void setAttack(int attack) {
        validateNonNegative(attack);
        this.eattack = attack;
    }
public void setHealth(int health) {
    validateNonNegative(health);
    this.ehealth = health;
    eisAlive = health > 0;
}
    public void setHeight(double height) {
        if(height < 0) {
            throw new IllegalArgumentException("number cannot be negative : " + height);
        }
        this.eheight = height;
    }
    public void setLevel(int level) {
        validateNonNegative(level);
        this.elevel = level;
    }
    public void setName(String name) {
        validateNotNull(name);
        this.ename = name;
    }
    public void setType(String type) {
        validateNotNull(type);
        this.etype = type;
    }

public void setSpeed(int speed) {
    validateNonNegative(speed);
    this.espeed = speed;
}
      // calculates the remaining health after an attack
public void attackCharacter(Character y){
        int attack = this.getAttack();
        int charhealth = y.getHealth(); 
        charhealth -= attack;
        if(charhealth < 0){
            charhealth = 0;
        }
        y.setHealth(charhealth);
        }

 // determines legendary boolean status based on the enemy's speed (if only the set speed is greater than 50)
public void setisLegendary(boolean legendary) {
    if (espeed > 50) {
        eisLegendary = true;
    } else {
        eisLegendary = false;
    }
}

// displays the character's health with battery (if the health is <30, then a red battery shows up but if >30, then a green battery)
public void printHealth() {
    if (ehealth >= 30) {
        System.out.println("🔋 " + ename + " Health: " + ehealth);
    } else {
        System.out.println("🪫 " + ename + " Health: " + ehealth);
    }
}
        
public String toString() {
    return "\n"
            + "+---------------------------------------+\n"
            + "|           ENEMY PROFILE \t\t|\n"
            + "+---------------------------------------+\n"
            + "|\t\t\t\t\t|\n"
            + "|🔷Name:      " + ename + "\t\t\t|\n"
            + "|🔥Type:      " + etype + "\t\t\t|\n"
            + "|🌊Level:     " + elevel + "\t\t\t|\n"
            + "|💎Rarity:    " + (eisLegendary ? "LEGENDARY\t\t\t|" : "NORMAL\t\t\t|") + "\n"

            + "|\t\t\t\t\t|\n"
            + "+---------------------------------------+\n"
            + "|            Vital Statistics\t\t|\n"
            + "+---------------------------------------+\n"
            + "|✅Status:    " + (eisAlive ? "ALIVE\t\t\t|" : "DEFEATED\t\t\t|") + "\n"
            + "|📏Height:    " + eheight + "m\t\t\t|\n"
            + "|🔪Attack:    " + eattack + "\t\t\t|\n"
            + "|🏃Speed:     " + espeed + "\t\t\t|\n"
            + "+---------------------------------------+\n";
    }

}

