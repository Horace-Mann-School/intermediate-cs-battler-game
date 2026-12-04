public class Type {


private ElementTypes element;


   // Makes sure element exists (either FIRE, WATER, or GRASS)
    public Type(ElementTypes element) {
    if (element == null) {
    throw new IllegalArgumentException("Element cannot be null"); 
            }


    this.element = element;
}


    public ElementTypes getElement() {
        return element;
    }


    public static double calculateMultiplier(ElementTypes attacking, ElementTypes defending) {
//
if (attacking == ElementTypes.FIRE) {
            if (defending == ElementTypes.GRASS) {
                return 2.0;
            } else if (defending == ElementTypes.WATER) {
                return 0.5;
            }
        } else if (attacking == ElementTypes.WATER) {
            if (defending == ElementTypes.FIRE) {
                return 2.0;
            } else if (defending == ElementTypes.GRASS) {
                return 0.5;
        }
        
        } else if (attacking == ElementTypes.GRASS) {
            if (defending == ElementTypes.WATER) {
                return 2.0;
            } else if (defending == ElementTypes.FIRE) {
                return 0.5;
        }
    }


        return 1.0;
    }

    public static void printTypeInteraction(ElementTypes attacking, ElementTypes defending) {


    double multiplier = calculateMultiplier(attacking, defending);

    if (multiplier == 2.0) {
        System.out.println("It's SUPA effective ⭐️!");
    } else if (multiplier == 0.5) {
        System.out.println("It's not very effective 🤨...");
    }
}


}

