
public class TestType {

      public static void main(String[] args) {

        // Test 0: A new Character starts at full health
         Character sample = new Character(
                  "Sample", 100, 1.0, 1,
                  new Type(ElementTypes.FIRE), 10, 10);

         check("new Character starts at full health",
                  sample.getHealth() == 100);

        // Test 1: F beats G
         check("FIRE vs GRASS = 2.0",
                  Type.calculateMultiplier(
                        ElementTypes.FIRE, ElementTypes.GRASS) == 2.0);

        // Test 2: G is weak against F
         check("GRASS vs FIRE = 0.5",
                  Type.calculateMultiplier(
                        ElementTypes.GRASS, ElementTypes.FIRE) == 0.5);

        // Test 3: W vs W = 1.0
         check("WATER vs WATER = 1.0",
                  Type.calculateMultiplier(
                        ElementTypes.WATER, ElementTypes.WATER) == 1.0);

        // Test 4: all nine combos
         check("FIRE vs FIRE = 1.0",
                  Type.calculateMultiplier(ElementTypes.FIRE, ElementTypes.FIRE) == 1.0);

         check("FIRE vs WATER = 0.5",
                  Type.calculateMultiplier(ElementTypes.FIRE, ElementTypes.WATER) == 0.5);

         check("FIRE vs GRASS = 2.0",
                  Type.calculateMultiplier(ElementTypes.FIRE, ElementTypes.GRASS) == 2.0);

         check("WATER vs FIRE = 2.0",
                  Type.calculateMultiplier(ElementTypes.WATER, ElementTypes.FIRE) == 2.0);

         check("WATER vs WATER = 1.0",
                  Type.calculateMultiplier(ElementTypes.WATER, ElementTypes.WATER) == 1.0);

         check("WATER vs GRASS = 0.5",
                  Type.calculateMultiplier(ElementTypes.WATER, ElementTypes.GRASS) == 0.5);

         check("GRASS vs FIRE = 0.5",
                  Type.calculateMultiplier(ElementTypes.GRASS, ElementTypes.FIRE) == 0.5);

         check("GRASS vs WATER = 2.0",
                  Type.calculateMultiplier(ElementTypes.GRASS, ElementTypes.WATER) == 2.0);

         check("GRASS vs GRASS = 1.0",
                  Type.calculateMultiplier(ElementTypes.GRASS, ElementTypes.GRASS) == 1.0);

        // Test 5: Super effective message
         System.out.println("\nTest 5: Expected: It's super effective!");
         Type.printTypeInteraction(ElementTypes.FIRE, ElementTypes.GRASS);

        // Test 6: no message
         System.out.println("\nTest 6: Expected: No message below");
         Type.printTypeInteraction(ElementTypes.FIRE, ElementTypes.FIRE);

        // Test 7: getElement()
         Type water = new Type(ElementTypes.WATER);

         check("getElement returns WATER",
                  water.getElement() == ElementTypes.WATER);

        // Test 8: Null constructor validation
         boolean exceptionThrown = false;

         try {
            new Type(null);
         } catch (IllegalArgumentException e) {
            exceptionThrown = true;
         }

         check("Type(null) throws IllegalArgumentException",
                  exceptionThrown);

        // Test 9: toString()
         Type fire = new Type(ElementTypes.FIRE);

         check("FIRE Type toString returns FIRE",
                  fire.toString().equals("FIRE"));

        // Test 10: Character stores a Type correctly
         Character grass = new Character(
                  "Grass", 100, 1.0, 1,
                  new Type(ElementTypes.GRASS), 10, 10);

         check("Character stores GRASS Type",
                  grass.getType().getElement() == ElementTypes.GRASS);
      }

      private static void check(String testName, boolean passed) {
         System.out.println(
            (passed ? "PASS  " : "FAIL  ") + testName);
      }
}
