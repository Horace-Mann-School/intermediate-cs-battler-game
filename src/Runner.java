/**
 * Sets up two ready-made fighters and starts a battle.
 * Use these Characters for testing so you don't have to build fighters first.
 */
public class Runner {

    public static void main(String[] args) {
        // name, maxHp, height (m), level, type, attack, speed
        Character sproutle = new Character("Sproutle", 100, 0.7, 5, new Type(ElementTypes.GRASS), 18, 45);
        Character emberpup = new Character("Emberpup", 90, 0.6, 5, new Type(ElementTypes.FIRE), 20, 50);
         sproutle.setMove(1,"Vine Whip",AttackCategories.ATTACK,ElementTypes.GRASS,0,0,null,0,null);
        sproutle.setMove(2,"Sleep Powder",AttackCategories.ATTACK,ElementTypes.GRASS,0,0,null,0,null);
        sproutle.setMove(3,"Idk yet",AttackCategories.ATTACK,ElementTypes.GRASS,0,0,null,0,null);
        emberpup.setMove(1,"Growl",AttackCategories.ATTACK,ElementTypes.FIRE,0,0,null,0,null);
        emberpup.setMove(2,"Fire Blast",AttackCategories.ATTACK,ElementTypes.FIRE,0,0,null,0,null);
        emberpup.setMove(3,"Torpedo",AttackCategories.ATTACK,ElementTypes.FIRE,0,0,null,0,null);
    
        // TODO (Sprites): give each character a Sprite
        // TODO (Type team): create each Character with a Type, like new
        // Type(ElementTypes.GRASS)
        // TODO (Move team): give each Character three moves
        // TODO (HeldItem team): give each Character a held item

        Player you = new Player("You", sproutle);
        Player rival = new Player("Rival", emberpup);

        // TODO (UsableItem team): give the human player three items

        Battle battle = new Battle(you, rival);
        battle.start();
    }
}
