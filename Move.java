/**
 * Move: written by the Move team.
 * See the "Move" section of the project handout for the full spec,
 * and TestMove.java for the scenarios your class must pass.
 */
public class Move {

    private ElementTypes type;
    private int power;
    private String name;
    private AttackCategories category;
    private double accuracy;
    private StatTypes stat;
    private int amount;
    private StatusEffect effect;
    
    public Move(String name, AttackCategories category, ElementTypes type, 
        double accuracy, int power, StatTypes stat, int amount, StatusEffect effect) {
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

    public int getPower() {
        return power;
    }
    
    public String getName() {
        return name;
    }

    public AttackCategories getCategory() {
        return category;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public StatTypes getStat() {
        return stat;
    }

    public int getAmount() {
        return amount;
    }

    public StatusEffect getEffect() {
        return effect;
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

    public void setStat(StatTypes stat) {
        Utility.validateNotNull(stat);
        this.stat = stat;
    }

    public void setAmount(int amount) {
        Utility.validateNonNegative(amount);
        this.amount = amount;
    }

    public void setEffect(StatusEffect effect) {
        this.effect = effect;
    }

}
