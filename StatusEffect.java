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

public StatusEffect(StatusTypes type, int turnsRemaining, int damagePerTurn, double selfHitChange){

}

public boolean onTurnStart(Character c){
    return false;
    

}

public boolean isExpired(){
    return false;
    if(turnsRemaining <= 0){
        return true;
    }
}

public int getTurnsRemaining(){
    return 0;

}

public StatusTypes type(){

}

@Override
public String toString() {
    // TODO Auto-generated method stub
    return super.toString();
}



    // TODO (StatusEffect team): instance variables, constructor(s), methods, toString()

}
