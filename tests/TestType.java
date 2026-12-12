/**
 * Tests for the Type team. Run this file on its own before you merge.
 *
 * For each test: build the objects you need, call your method, and use check()
 * to print PASS or FAIL. Test 0 shows the pattern using code that's already provided.
 */
public class TestType {

    public static void main(String[] args) {
        // Test 0 (example): a new Character starts at full health
        Character sample = new Character("Sample", 100, 1.0, 1, new Type(ElementTypes.FIRE), 10, 10);
        check("new Character starts at full health", sample.getHealth() == 100);

        // Test 1: calculateMultiplier(FIRE, GRASS) returns 2.0

        // Test 2: calculateMultiplier(GRASS, FIRE) returns 0.5

        // Test 3: calculateMultiplier(WATER, WATER) returns 1.0

        // Test 4: all nine attacking/defending pairs match the type chart in the handout

        // Test 5: printTypeInteraction(FIRE, GRASS) prints "It's super effective!"
        //         (no check() here: run it and read the output)

        // Test 6: printTypeInteraction(FIRE, FIRE) prints nothing

        // Test 7: new Type(ElementTypes.WATER).getElement() returns WATER

        // Test 8: new Type(null) throws an IllegalArgumentException
        //         (hint: put it in a try block and call check() in the catch)

        // Test 9: toString() of a FIRE Type returns "FIRE"

        // Test 10 (after your Character changes): a Character made with
        //          new Type(ElementTypes.GRASS) returns a Type whose element is GRASS
    }

    /** Prints PASS or FAIL next to the test's name. */
    private static void check(String testName, boolean passed) {
        System.out.println((passed ? "PASS  " : "FAIL  ") + testName);
    }
}
