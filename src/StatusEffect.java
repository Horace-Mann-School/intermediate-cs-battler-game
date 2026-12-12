/**
 * StatusEffect: written by the StatusEffect team.
 * See the "StatusEffect" section of the project handout for the full spec,
 * and TestStatusEffect.java for the scenarios your class must pass.
 */
public class StatusEffect {

    private StatusTypes type;
    private int turnsRemaining;
    private int damagePerTurn;
    private double selfHitChance;

public StatusEffect(StatusTypes type, int turnsRemaining, int damagePerTurn, double selfHitChance){

    if(type==null){
        throw new IllegalArgumentException("Type can't be null");
    }

    if (turnsRemaining <1){
        throw new IllegalArgumentException("Turns can't be less than 1");
    }
    if(selfHitChance<0.0 || selfHitChance > 1.0){
        throw new IllegalArgumentException("Chance must be between 0 and 1");
    }


    this.type = type;
    this.turnsRemaining = turnsRemaining;
    this.damagePerTurn = damagePerTurn;
    this.selfHitChance = selfHitChance;

}


public boolean onTurnStart(Character c){
    //How status interacts with turns
    turnsRemaining--;

    if (type == StatusTypes.POISON){

        c.takeDamage(damagePerTurn);
        System.out.println(c.getName() + " is hurt by poison!🤮");

        return true;

    }

    if(type == StatusTypes.SLEEP) {
        System.out.println(c.getName() + "is fast asleep😴");
        return false;


    }

    if(type == StatusTypes.CONFUSED){
        if (Math.random() < selfHitChance){
            c.takeDamage(damagePerTurn);

        System.out.println(c.getName() + " is hurt in confusion");
        return false;
    
    } else {

        return true;

    }

}

return true;
}
        

public boolean isExpired(){
    if(turnsRemaining <= 0){
        return true;
    } else{
    return false;
    }
}

public int getTurnsRemaining(){
    return turnsRemaining;

}

public StatusTypes getType(){
    return type;
}

@Override
public String toString() {
    // TODO Auto-generated method stub
    return type + "(" + turnsRemaining + "turns left)";
}



    // TODO (StatusEffect team): instance variables, constructor(s), methods, toString()

}
