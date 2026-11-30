import java.util.Scanner;
public class Battle {
    private Scanner kb;
    private int numberOfTurns;
    private int currentTurn;
    private boolean playerTurn;

    public Battle() {
        kb = new Scanner(System.in);
        numberOfTurns = 1;
        currentTurn = 2;
    }
    
    public void startBattle(Character c, Enemy e) {

        while(c.getisAlive() && e.getisAlive()) {
            System.out.print(c.toString());
            System.out.print(e.toString());
            System.out.print("Enter an option: ");
            String option = kb.nextLine();
            System.out.println("Option entered was " + option);
            //decide speed
            turnOrder(c,e);
            //While loop using variables currentTurn and numberOfTurns to run loop twice 
            //(adds to currentTurn every loop, but to numberOfTurns every two loops), 
            //switching whose turn it is based on the turn order
            while(getCurrentTurn()/2 == getNumberOfTurns() && c.getisAlive() && e.getisAlive()) {
                if (playerTurn) {
                    c.attackEnemy(e);
                } else {
                    e.attackCharacter(c);
                }
                playerTurn = !playerTurn;
                currentTurn += 1;
                System.out.println(currentTurn);
            }
            numberOfTurns += 1;
            
        }
        //When the battle loop stops, prints that the battle is over
        System.out.println("Battle Over!");
        if (e.getHealth() == 0) {
            System.out.println("Winner is " + c.getName());
        } else if (c.getHealth() == 0) {
            System.out.println("Winner is " + e.getName());
        }


    }

    public void turnOrder(Character c, Enemy e) {
        //Decides turn order, using whichever has more speed, if it's tied, it becomes a 50/50 (could change in the future)
        if (c.getSpeed() > e.getSpeed()) {
                setPlayerTurn(true);
            } else if (c.getSpeed() > e.getSpeed()) {
                //Math.random to generate a number from 0-1, making the turn order a fifty-fifty chance for either to move first
                if (Math.random() >= 0.5) {
                    setPlayerTurn(true);
                } else {
                    setPlayerTurn(false);
                }
            } else {
                setPlayerTurn(false);
            }
    } 

    //Accessors and Mutators
    public int getNumberOfTurns() {
        return numberOfTurns;
    }
    public int getCurrentTurn() {
        return currentTurn;
    }
    public boolean getPlayerTurn() {
        return playerTurn;
    }

    public void setNumberOfTurns(int numberOfTurns) {
        Utility.validateNonNegative(numberOfTurns);
        this.numberOfTurns = numberOfTurns;
    }
    public void setCurrentTurn(int currentTurn) {
        Utility.validateNonNegative(currentTurn);
        this.currentTurn = currentTurn;
    }
    public void setPlayerTurn(boolean playerTurn) {
        this.playerTurn = playerTurn;
    }
}
