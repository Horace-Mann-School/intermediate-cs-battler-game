/**
 * Tests for the HeldItem team. Run this file on its own before you merge.
 *
 * For each test: build the objects you need, call your method, and use check()
 * to print PASS or FAIL. Test 0 shows the pattern using code that's already provided.
 */
public class TestHeldItem {

    public static void main(String[] args) {
        // Test 0 (example): takeDamage lowers health by the full amount with no item
        Character sample = new Character("Sample", 100, 1.0, 1, new Type(ElementTypes.FIRE), 10, 10);
        sample.takeDamage(30);
        check("no item: takeDamage(30) leaves 70 health", sample.getHealth() == 70);

        // Test 1: a Power Band (attackMultiplier 1.2) turns 30 damage into 36
          
        // Test 2: an Iron Shield (damageReduction 0.2) turns 30 damage into 24

        // Test 3: an item with neutral values returns damage unchanged from both methods

        // Test 4: an Antidote Charm blocks a poison StatusEffect

        // Test 5: an Antidote Charm does not block a sleep StatusEffect

        // Test 6: blocksStatus(null) returns false

        // Test 7: the constructor throws an IllegalArgumentException for damageReduction 1.0

        // Test 8: the constructor throws an IllegalArgumentException for attackMultiplier 0

        // Test 9: a Character holding an Iron Shield loses 24 health from takeDamage(30)

        // Test 10: a Character holding an Antidote Charm can't be poisoned:
        //          applyStatus returns false (needs the StatusEffect team's code)

        // Test 11: toString() of an Iron Shield mentions only its damage reduction
    }

    /** Prints PASS or FAIL next to the test's name. */
    private static void check(String testName, boolean passed) {
        System.out.println((passed ? "PASS  " : "FAIL  ") + testName);
    }
}
