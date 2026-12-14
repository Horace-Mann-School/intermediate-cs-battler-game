/**
 * Move: written by the Move team.
 * See the "Move" section of the project handout for the full spec,
 * and TestMove.java for the scenarios your class must pass.
 */
public class Move {

    // TODO (Move team): instance variables, constructor(s), methods, toString()
 private ElementTypes type;
    private int power;
    private String name;
    private AttackCategories category;
    private double accuracy;
    private StatType stat;
    private int amount;
    private StatusEffect effect;
    
    public Move(String name, AttackCategories category, ElementTypes type, 
        double accuracy, int power, StatType stat, int amount, StatusEffect effect) {
            setName(name);
            setCategory(category);
            setType(type);
            setAccuracy(accuracy);
            setPower(power);
            setStat(stat);
            setAmount(amount);
            setEffect(effect);
    }

    // ----- accessors -----

    public ElementTypes getType() {
        return type;
    }
    
    public String getName() {
        return name;
    }

    public AttackCategories getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return getName() + " (" + getType() + ", " + getCategory() + ", " + power + ")";
    }

    // ----- mutators -----

    public void setType(ElementTypes type) {
        Utility.validateNotNull(type);
        this.type = type;
    }

    public void setPower(int power) {
        Utility.validateNonNegative(power);
        this.power = power;
    }

    public void setName(String name) {
        Utility.validateNotNull(name);
        this.name = name;
    }

    public void setCategory(AttackCategories category) {
        Utility.validateNotNull(category);
        this.category = category;
    }

    public void setAccuracy(double accuracy) {
        Utility.validateInRange(accuracy, 0.0, 1.0);
        this.accuracy = accuracy;
    }

    public void setStat(StatType stat) {
       // Utility.validateNotNull(stat);
        this.stat = stat;
    }

    public void setAmount(int amount) {
        Utility.validateNonNegative(amount);
        this.amount = amount;
    }

    public void setEffect(StatusEffect effect) {
        this.effect = effect;
    }

    // ------ battle methods ------

    public void execute(Character user, Character target) {

        //accuracy check
        if (Math.random() >= accuracy) {
            System.out.println(user.getName() + "'s " + getName() + " missed!");
            return;
        } else {
            System.out.println(user.getName() + " used " + getName() + "!");
        }

        //Check whether the move is an attack, buff, or status move
        if (getCategory() == AttackCategories.ATTACK) {
            //ATTACK move
            int damage = (int) ((((power * user.getAttack())/50 + 2) * Type.calculateMultiplier(type, target.getType().getElement()))
            * (0.85 + Math.random() * 0.15));
            target.takeDamage(damage);
        } else if (getCategory() == AttackCategories.BUFF) {
            //BUFF move
            user.increaseStat(stat, amount);
            //stat.name().toLowerCase() makes the enum lowercase
            System.out.println(user.getName() + "'s " + stat.name().toLowerCase() + " rose!");
        } else if (getCategory() == AttackCategories.INFLICT) {
            //INFLICT move
            if(target.applyStatus(effect)) {
                System.out.println("But it failed!");
            }
        }
    }
}
