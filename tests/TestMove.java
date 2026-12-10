import java.lang.annotation.ElementType;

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
        Character sample = new Character("Sample", 100, 1.0, 1, "FIRE", 50, 10);
        sample.takeDamage(30);
        check("takeDamage(30) leaves 70 health", sample.getHealth() == 70);

        // Test 1: an ATTACK move with accuracy 1.0 lowers the target's health
        boolean test1;
        Character sample2 = new Character("Sample", 100, 1.0, 1, "WATER", 50, 10);
        sample.setMove(1, "Ember", MoveTypes.ATTACK, ElementType.FIRE, 1.0, 40, null, null, null);
        if (sample2.getHealth() < 100) {
            test1 = true;
        }
        check("Test 1", test1);
        // Test 2: a move with accuracy 0.0 never changes the target's health
        //         (run it 20 times in a loop)
        for(int i = 0; i < 20; i++) {

        }
        check("Test 2", test2);
        // Test 3: a super effective move (FIRE vs GRASS) does more damage than the same
        //         move against a neutral target (needs the Type team's code)

        check("Test 3", test3);
        // Test 4: a BUFF move raises the user's attack by its amount

        check("Test 4", test4);
        // Test 5: a BUFF move does not change the target at all

        check("Test 5", test5);
        // Test 6: an INFLICT move with accuracy 1.0 gives the target a status
        //         (needs the StatusEffect team's code)

        check("Test 6", test6);
        // Test 7: the constructor throws an IllegalArgumentException for accuracy 1.5

        check("Test 7", test7);
        // Test 8: the constructor throws an IllegalArgumentException for a null name

        check("Test 8", test8);
        // Test 9: getMove(1), getMove(2), and getMove(3) return the three moves you set

        check("Test 9", test9);
        // Test 10: getMove(4) throws an IllegalArgumentException

        check("Test 10", test10);
        // Test 11: increaseStat(StatType.SPEED, 5) raises speed by 5 and leaves attack alone

        check("Test 11", test11);
    }

    /** Prints PASS or FAIL next to the test's name. */
    private static void check(String testName, boolean passed) {
        System.out.println((passed ? "PASS  " : "FAIL  ") + testName);
    }
}
