/**
 * A player in the battle. Each Player owns one Character.
 * Both the human player and the enemy are Players.
 */
public class Player {

    private String name;
    private Character character;
    //initiates 3 slots for usableitems
    private UsableItem item1;
    private UsableItem item2;
    private UsableItem item3;

    public Player(String name, Character character) {
        Utility.validateNotNull(name);
        Utility.validateNotNull(character);
        this.name = name;
        this.character = character;
        item1 = new UsableItem("Potion", ItemType.HEAL, 20, null);
    }

    public String getName() {
        return name;
    }

    public Character getCharacter() {
        return character;
    }

    public UsableItem getItem(int slot) {
        if (slot == 1) {
            return item1;
        }
        else if (slot == 2) {
            return item2;
        }
        else if (slot == 3) {
            return item3;
        }
        throw new IllegalArgumentException("slot must be one of the availible ones"); 
    }

    public void useItem(int slot, Character target) {
        if (slot == 1) {
            item1.use(target);
            item1 = null;
        } else if (slot == 2) {
            item2.use(target);
            item2 = null;
        } else if (slot == 3) {
            item3.use(target);
            item3 = null;
        } else {
            throw new IllegalArgumentException("slot must be one of the availible ones");
        }
    }

    public boolean hasItems() {
        if (item1 == null && item2 == null && item3 == null) {
            return false;
        } else {
            return true;
        }
    }
}
