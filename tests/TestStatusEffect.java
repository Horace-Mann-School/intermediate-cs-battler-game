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
        // Test 0 (example): a new Character is not fainted
        Character sample = new Character("Sample", 100, 1.0, 1, "FIRE", 10, 10);
        check("new Character is not fainted", !sample.isFainted());

        // Test 1: poison (5 turns, 8 damage) lowers health by 8 and onTurnStart returns true
        
        Character test1 = new Character("Pikachu", 50, 2.0, 1, "electric", 5, 5);
        StatusEffect poison = new StatusEffect(StatusTypes.POISON, 5, 8, 0);

        check("poison", poison.onTurnStart(test1) &&  test1.getHealth() == 42);

        // Test 2: sleep makes onTurnStart return false and does no damage

    Character test2 = new Character("Pikachu", 50, 2.0, 1, "electric", 5, 5);
        StatusEffect sleep = new StatusEffect(StatusTypes.SLEEP, 6, 8, 0);

        check("sleep", !sleep.onTurnStart(test2) && test2.getHealth() == 50);

        // Test 3: confused with selfHitChance 1.0 always does damage and returns false

    Character test3 = new Character("Pikachu3", 50, 6, 7, "electric", 8, 8);
        StatusEffect confused = new StatusEffect(StatusTypes.CONFUSED, 6, 8, 1);

        check("confusion", !confused.onTurnStart(test3) && test3.getHealth() == 42);
        
        // Test 4: confused with selfHitChance 0.0 never does damage and returns true

    Character test4 = new Character("Pikachu 4", 50, 8, 2, "electric", 20, 5);
    StatusEffect confused2 = new StatusEffect(StatusTypes.CONFUSED, 6,8,0);
    
    check("confusion", confused2.onTurnStart(test4) && test4.getHealth() == 50);

        // Test 5: turnsRemaining goes down by 1 each time onTurnStart runs
    
    Character test5 = new Character("Pikachu 5", 50, 8, 2, "electric", 20, 5);
    StatusEffect poison2 = new StatusEffect(StatusTypes.POISON, 5, 0, 0);
    poison2.onTurnStart(test5);

    check("turns remaining decreases by 1 with on turn start", poison2.getTurnsRemaining() == 4);

        // Test 6: a 2-turn sleep is expired after onTurnStart runs twice

        Character test6 = new Character("Pikachu 6", 50, 8, 2, "electric", 20, 5);
        StatusEffect sleep2 = new StatusEffect(StatusTypes.SLEEP, 2, 0, 0);

        sleep2.onTurnStart(test6);
        sleep2.onTurnStart(test6);

        check("2-turn sleep expires after onTurnStart runs twice", sleep2.isExpired());
    
        // Test 7: copy constructor: running onTurnStart on the copy does not change
        //         the original's turnsRemaining

        //Test 7 was removed in the instructions

        // Test 8: applyStatus returns true for a Character with no status

        Character test8 = new Character("Pikachu 8", 50, 8, 2, "electric", 20, 5);
        StatusEffect poison3 = new StatusEffect(StatusTypes.POISON, 5, 8, 0.0);

        check("applyStatus returns true", test8.applyStatus(poison3));



        // Test 9: applyStatus returns false when the Character already has a status

         Character test9 = new Character("Pikachu 8", 50, 8, 2, "electric", 20, 5);
         StatusEffect poison4 = new StatusEffect(StatusTypes.POISON, 5, 8, 0.0);
      
         test9.applyStatus(poison4);

         check("applyStatus returns false", !test9.applyStatus(poison4));


        // Test 10: after a 2-turn sleep, canAct() returns false, false, then true,
        //          and the status is null at the end

        Character test10 = new Character("Pikachu 8", 50, 8, 2, "electric", 20, 5);
         StatusEffect sleep3 = new StatusEffect(StatusTypes.SLEEP, 5, 8, 0.0);
        
            System.out.println(test10.canAct());

        sleep3.onTurnStart(test10);

        System.out.println(test10.canAct());

        sleep3.onTurnStart(test10);

                System.out.println(test10.canAct());

        //check("after 2 sleep canAct returns false then false then true then null", !test10.canAct() && !test10.canAct() && test10.canAct() && test10.getStatus() == null);
        

        // Test 11: two Characters hit by the same StatusEffect object count down separately

        // Test 12: the constructor throws an IllegalArgumentException for turnsRemaining 0

        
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
