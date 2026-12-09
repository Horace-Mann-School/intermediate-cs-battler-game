import javax.net.ssl.SSLEngineResult.Status;

/**
 * Tests for the StatusEffect team. Run this file on its own before you merge.
 *
 * For each test: build the objects you need, call your method, and use check()
 * to print PASS or FAIL. Test 0 shows the pattern using code that's already provided.
 *
 * Confusion uses randomness. Make a test predictable by using selfHitChance 1.0
 * (always hits itself) or 0.0 (never does).
 */
public class TestStatusEffect {

    public static void main(String[] args) {
        // Test 0 (example): a new Character is not fainted
        Character sample = new Character("Sample", 100, 1.0, 1, "FIRE", 10, 10);
        check("new Character is not fainted", !sample.isFainted());

        // Test 1: poison (5 turns, 8 damage) lowers health by 8 and onTurnStart returns true
        
        StatusEffect poison = new StatusEffect(StatusTypes, 5, 8, 0);
        check(" ", !poison.onTurnStart(Character));
    
        
        // Test 2: sleep makes onTurnStart return false and does no damage

        // Test 3: confused with selfHitChance 1.0 always does damage and returns false

        // Test 4: confused with selfHitChance 0.0 never does damage and returns true

        // Test 5: turnsRemaining goes down by 1 each time onTurnStart runs

        // Test 6: a 2-turn sleep is expired after onTurnStart runs twice

        // Test 7: copy constructor: running onTurnStart on the copy does not change
        //         the original's turnsRemaining

        // Test 8: applyStatus returns true for a Character with no status

        // Test 9: applyStatus returns false when the Character already has a status

        // Test 10: after a 2-turn sleep, canAct() returns false, false, then true,
        //          and the status is null at the end

        // Test 11: two Characters hit by the same StatusEffect object count down separately

        // Test 12: the constructor throws an IllegalArgumentException for turnsRemaining 0
    }

    /** Prints PASS or FAIL next to the test's name. */
    private static void check(String testName, boolean passed) {
        System.out.println((passed ? "PASS  " : "FAIL  ") + testName);
    }
}
