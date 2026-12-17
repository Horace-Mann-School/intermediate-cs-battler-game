/**
 * Sets up two ready-made fighters and starts a battle.
 * Use these Characters for testing so you don't have to build fighters first.
 */
public class Runner {

    public static void main(String[] args) {
        // Character sproutle = CharacterDex.ALL_CHARACTERS[0];
        // Character emberpup = CharacterDex.ALL_CHARACTERS[1];
        // Character purrmafrost = CharacterDex.ALL_CHARACTERS[2];
        // Character moltipillar = CharacterDex.ALL_CHARACTERS[3];

        // TODO (Sprites): give each character a Sprite1
        // purrmafrost.setSprite(new Sprite(CharacterDex.ALL_SPRITES[2]));
        // moltipillar.setSprite(new Sprite(CharacterDex.ALL_SPRITES[3]));
        // TODO (Type team): create each Character with a Type, like new
        // name, maxHp, height (m), level, type, attack, speed
        Character sproutle = new Character("Sproutle", 100, 0.7, 5, new Type(ElementTypes.GRASS), 18, 45);
        sproutle.setSprite(new Sprite(CharacterDex.ALL_SPRITES[0]));
        Character emberpup = new Character("Emberpup", 90, 0.6, 5, new Type(ElementTypes.FIRE), 20, 50);
        emberpup.setSprite(new Sprite(CharacterDex.ALL_SPRITES[1]));
        
        // Type(ElementTypes.GRASS)
        sproutle.setMove(1, "Vine Whip", AttackCategories.ATTACK, ElementTypes.GRASS, 1.0, 60, null, 0, null);
        sproutle.setMove(2, "Sleep Powder", AttackCategories.INFLICT, ElementTypes.GRASS, 0.75, 0, null, 0,
                new StatusEffect(StatusTypes.SLEEP, 2, 0, 0));
        sproutle.setMove(3, "Growth", AttackCategories.BUFF, ElementTypes.GRASS, 1.0, 0, StatType.ATTACK, 1, null);
        emberpup.setMove(1, "Ember", AttackCategories.ATTACK, ElementTypes.FIRE, 1.0, 40, null, 0, null);
        emberpup.setMove(2, "Agility", AttackCategories.BUFF, ElementTypes.FIRE, 1.0, 0, StatType.SPEED, 2, null);
        emberpup.setMove(3, "Toxic", AttackCategories.INFLICT, ElementTypes.FIRE, 0.90, 0, null, 0,
                new StatusEffect(StatusTypes.POISON, 5, 4, 0));

        // TODO (HeldItem team): give each Character a held item

        Player you = new Player("You", sproutle);
        Player rival = new Player("Rival", emberpup);

        // TODO (UsableItem team): give the human player three items

        Battle battle = new Battle(you, rival);
        battle.start();
    }
}
