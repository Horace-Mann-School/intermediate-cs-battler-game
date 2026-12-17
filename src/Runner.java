/**
 * Sets up two ready-made fighters and starts a battle.
 * Use these Characters for testing so you don't have to build fighters first.
 */
public class Runner {

    public static void main(String[] args) {
        // name, maxHp, height (m), level, type, attack, speed
        Character sproutle = new Character("Sproutle", 100, 0.7, 5, "GRASS", 18, 45);
        Character emberpup = new Character("Emberpup", 90, 0.6, 5, "FIRE", 20, 50);

        //Give each fighter its own art. Characters without one will get the Sprite.DEFAULT_SPRITE
        Sprite sproutleSprite = new Sprite(CharacterDex.ALL_SPRITES[0]);
        sproutle.setSprite(sproutleSprite);
        Sprite emberpupSprite = new Sprite(CharacterDex.ALL_SPRITES[1]);
        emberpup.setSprite(emberpupSprite);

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
