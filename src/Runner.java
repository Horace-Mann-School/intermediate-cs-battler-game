/**
 * Sets up two ready-made fighters and starts a battle.
 * Use these Characters for testing so you don't have to build fighters first.
 */
public class Runner {

    public static void main(String[] args) {
        // name, maxHp, height (m), level, type, attack, speed
        Character sproutle = new Character("Sproutle", 100, 0.7, 5, "GRASS", 18, 45);
        Character emberpup = new Character("Emberpup", 90, 0.6, 5, "FIRE", 20, 50);

        sproutle.setSprite(new Sprite(CharacterDex.ALL_SPRITES[0])); //i know that this sets it to be the carrot, not a sproutle
        emberpup.setSprite(new Sprite(CharacterDex.ALL_SPRITES[2])); //i know that this sets it to be the slug, not a sproutle this is tempoarary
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
