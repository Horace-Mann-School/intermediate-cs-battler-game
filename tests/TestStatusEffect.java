import java.nio.charset.CharacterCodingException;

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
        
        boolean exceptionThrown = false;
        try{ //I don't think we learned try yet so I had to search it up
            StatusEffect invalid = new 
 StatusEffect(StatusTypes.POISON, 0, 8, 0.0);

        } catch(IllegalArgumentException e){
            exceptionThrown = true;
        }
check("constructor rejects zero turns", exceptionThrown); 
    
    }

    /** Prints PASS or FAIL next to the test's name. */
    private static void check(String testName, boolean passed) {
        System.out.println((passed ? "PASS  " : "FAIL  ") + testName);
    }
}
