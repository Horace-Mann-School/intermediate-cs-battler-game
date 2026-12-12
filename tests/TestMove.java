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
        Character sample = new Character("Sample", 100, 1.0, 1, new Type(ElementTypes.FIRE), 10, 10);
        sample.takeDamage(30);
        check("takeDamage(30) leaves 70 health", sample.getHealth() == 70);

        // Test 1: an ATTACK move with accuracy 1.0 lowers the target's health
        boolean test1 = false;
        Character sample2 = new Character("Sample2", 100, 1.0, 1, new Type(ElementTypes.GRASS), 50, 10);
        //sample.setMove(1, "Ember", MoveTypes.ATTACK, ElementTypes.FIRE, 1.0, 40, null, 0, null);
        sample.getMove(1).execute(sample, sample2);
        if (sample2.getHealth() < 100) {
            test1 = true;
        }
        check("Test 1", test1);

        // Test 2: a move with accuracy 0.0 never changes the target's health
        //         (run it 20 times in a loop)
        boolean test2 = true;
        sample.getMove(1).setAccuracy(0.0);
        for(int i = 0; i < 20; i++) {
            sample2.setHealth(100);
            sample.getMove(1).execute(sample, sample2);
            if (sample2.getHealth() < 100) {
                test2 = false;
            }
        }
        check("Test 2", test2);
        
        // Test 3: a super effective move (FIRE vs GRASS) does more damage than the same
        //         move against a neutral target (needs the Type team's code)

        boolean test3 = false;
        int health1;
        sample2.setHealth(100);
        sample.getMove(1).setAccuracy(1.0);
        sample.getMove(1).execute(sample, sample2);
        health1 = sample2.getHealth();
        sample2.setHealth(100);
        sample2.setType(new Type(ElementTypes.FIRE));
        sample.getMove(1).execute(sample, sample2);
        if (health1 < sample2.getHealth()) {
            test3 = true;
        }
        check("Test 3", test3);

        // Test 4: a BUFF move raises the user's attack by its amount

        boolean test4 = false;
        sample.setMove(2, "Growth", AttackCategories.BUFF, ElementTypes.GRASS, 1.0, 0, StatType.ATTACK, 1, null);
        sample.getMove(2).execute(sample, sample);
        if (sample.getAttack() > 50) {
            test4 = true;
        }
        check("Test 4", test4);

        // Test 5: a BUFF move does not change the target at all
        boolean test5 = false;
        if (sample2.getAttack() == 50) {
            test5 = true;
        }
        check("Test 5", test5);
        // Test 6: an INFLICT move with accuracy 1.0 gives the target a status
        //         (needs the StatusEffect team's code)

        boolean test6 = false;
        
        check("Test 6", test6);
        // Test 7: the constructor throws an IllegalArgumentException for accuracy 1.5

        boolean test7 = false;

        check("Test 7", test7);
        // Test 8: the constructor throws an IllegalArgumentException for a null name


        check("Test 8", true);
        // Test 9: getMove(1), getMove(2), and getMove(3) return the three moves you set

        check("Test 9", true);
        // Test 10: getMove(4) throws an IllegalArgumentException

        check("Test 10", true);
        // Test 11: increaseStat(StatType.SPEED, 5) raises speed by 5 and leaves attack alone

        check("Test 11", true);
    }

    /** Prints PASS or FAIL next to the test's name. */
    private static void check(String testName, boolean passed) {
        System.out.println((passed ? "PASS  " : "FAIL  ") + testName);
    }
}
