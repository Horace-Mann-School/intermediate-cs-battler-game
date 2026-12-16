/**
 * Tests for the UsableItem team. Run this file on its own before you merge.
 *
 * For each test: build the objects you need, call your method, and use check()
 * to print PASS or FAIL. Test 0 shows the pattern using code that's already provided.
 */
public class TestUsableItem {

    public static void main(String[] args) {
        // Test 0 (example): health never goes below 0
        Character sample = new Character("Sample", 100, 1.0, 1, new Type(ElementTypes.FIRE), 10, 10);
        sample.takeDamage(500);
        check("health stops at 0", sample.getHealth() == 0);
        check("a Character at 0 health is fainted", sample.isFainted());
        // Test 1: a Potion (HEAL, 20) raises health from 50 to 70
        Character sample1 = new Character("Sample", 100, 1.0, 1,new Type(ElementTypes.FIRE), 10, 10);
        sample1.setHealth(50);
        UsableItem potion = new UsableItem("Neww", ItemType.HEAL, 20, null);
        potion.use(sample1);
        check("potion raises health from 50 to 70", sample1.getHealth() == 70);
        // Test 2: a Potion used at 95 out of 100 health stops at 100

        // Test 3: a Potion used on a fainted Character leaves health at 0
        Character newone = new Character("Neh", 100, 5, 10, new Type(ElementTypes.FIRE), 7, 10);
        newone.setHealth(0);
        potion.use(newone);
        check("new one hasnot been revived", newone.isFainted());
        // Test 4: an X-Attack (BUFF, 10, ATTACK) raises attack by 10
        //         (needs the Move team's increaseStat)
        UsableItem xattack = new UsableItem("X-Attack", ItemType.BUFF, 10, StatType.ATTACK);
        System.out.println(newone.getAttack());
        xattack.use(newone);
        System.out.println(newone.getAttack());
        check("new one has raised attack", newone.getAttack() == 17);
        // Test 5: the constructor throws an IllegalArgumentException for amount 0
        boolean zeroAmountThrows = false;
        try {
            new UsableItem("neww", ItemType.BUFF, 0, StatType.ATTACK);
        } catch (IllegalArgumentException e) {
            zeroAmountThrows = true;
        }
        check("amount 0 throws IllegalArgumentException", zeroAmountThrows);
        // Test 6: the constructor throws an IllegalArgumentException for a BUFF item with a null stat
        boolean nullStatThrows = false;
        try {
            new UsableItem("neww", ItemType.BUFF, 10, null);
        } catch (IllegalArgumentException e) {
            nullStatThrows = true;
        }
        check("BUFF item with null stat throws IllegalArgumentException", nullStatThrows);
        // Test 7: after useItem(1, ...), slot 1 is empty

        // Test 8: hasItems() is true with one item left and false after all three are used

        // Test 9: toString() of a Potion reads like "Potion (heals 20 HP)"
    }

    /** Prints PASS or FAIL next to the test's name. */
    private static void check(String testName, boolean passed) {
        System.out.println((passed ? "PASS  " : "FAIL  ") + testName);
    }
}
