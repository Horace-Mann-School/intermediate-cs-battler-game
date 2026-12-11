/**
 * Tests for the Move team. Run this file on its own before you merge.
 *
 * For each test: build the objects you need, call your method, and use check()
 * to print PASS or FAIL. Test 0 shows the pattern using code that's already provided.
 *
 * Moves use randomness. Make a test predictable by using accuracy 1.0 (always hits)
 * or 0.0 (always misses), or by running the move many times in a loop.
 */
public class TestMove {

    public static void main(String[] args) {
        // Test 0 (example): takeDamage lowers health
        Character sample = new Character("Sample", 100, 1.0, 1, new Type(ElementTypes.FIRE), 10, 10);
        sample.takeDamage(30);
        check("takeDamage(30) leaves 70 health", sample.getHealth() == 70);

        // Test 1: an ATTACK move with accuracy 1.0 lowers the target's health

        // Test 2: a move with accuracy 0.0 never changes the target's health
        //         (run it 20 times in a loop)

        // Test 3: a super effective move (FIRE vs GRASS) does more damage than the same
        //         move against a neutral target (needs the Type team's code)

        // Test 4: a BUFF move raises the user's attack by its amount

        // Test 5: a BUFF move does not change the target at all

        // Test 6: an INFLICT move with accuracy 1.0 gives the target a status
        //         (needs the StatusEffect team's code)

        // Test 7: the constructor throws an IllegalArgumentException for accuracy 1.5

        // Test 8: the constructor throws an IllegalArgumentException for a null name

        // Test 9: getMove(1), getMove(2), and getMove(3) return the three moves you set

        // Test 10: getMove(4) throws an IllegalArgumentException

        // Test 11: increaseStat(StatType.SPEED, 5) raises speed by 5 and leaves attack alone
    }

    /** Prints PASS or FAIL next to the test's name. */
    private static void check(String testName, boolean passed) {
        System.out.println((passed ? "PASS  " : "FAIL  ") + testName);
    }
}
