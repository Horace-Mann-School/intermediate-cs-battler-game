/**
 * Sets up two ready-made fighters and starts a battle.
 * Use these Characters for testing so you don't have to build fighters first.
 */
public class Runner {

    public static void main(String[] args) {
        Character sproutle = CharacterDex.ALL_CHARACTERS[0];
        Character emberpup = CharacterDex.ALL_CHARACTERS[1];
        Character purrmafrost = CharacterDex.ALL_CHARACTERS[2];
        Character moltipillar = CharacterDex.ALL_CHARACTERS[3];

        sproutle.setSprite(new Sprite(CharacterDex.ALL_SPRITES[0]));
        emberpup.setSprite(new Sprite(CharacterDex.ALL_SPRITES[1]));
        purrmafrost.setSprite(new Sprite(CharacterDex.ALL_SPRITES[2]));
        moltipillar.setSprite(new Sprite(CharacterDex.ALL_SPRITES[3]));
        // TODO (Type team): create each Character with a Type, like new
        // Type(ElementTypes.GRASS)
        // TODO (Move team): give each Character three moves
        // TODO (HeldItem team): give each Character a held item

        Player you = new Player("You", purrmafrost);
        Player rival = new Player("Rival", moltipillar);

        // TODO (UsableItem team): give the human player three items

        Battle battle = new Battle(you, rival);
        battle.start();
    }
}
