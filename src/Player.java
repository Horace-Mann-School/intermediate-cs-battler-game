/**
 * A player in the battle. Each Player owns one Character.
 * Both the human player and the enemy are Players.
 */
public class Player {

    private String name;
    private Character character;

    // TODO (UsableItem team): item1, item2, item3 (an empty slot is null)

    public Player(String name, Character character) {
        Utility.validateNotNull(name);
        Utility.validateNotNull(character);
        this.name = name;
        this.character = character;
    }

    public String getName() {
        return name;
    }

    public Character getCharacter() {
        return character;
    }

    // TODO (UsableItem team): useItem(int slot, Character target) and hasItems()
}
 