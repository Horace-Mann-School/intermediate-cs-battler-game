import java.util.Scanner;
public class Battle {
    
    public static void startBattle(Character c, Enemy e) {
        Scanner kb = new Scanner(System.in);
        int numberOfTurns = 1;
        int currentTurn = 2;
        boolean playerTurn = false;

        while(c.getisAlive() && e.getisAlive()) {
            System.out.print(c.toString());
            System.out.print(e.toString());
            System.out.print("Enter an option: ");
            String option = kb.nextLine();
            System.out.println("Option entered was " + option);
            //decide speed
            turnOrder(c,e);
            while(currentTurn/2 == numberOfTurns && c.getisAlive() && e.getisAlive()) { 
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
        System.out.println("Battle Over!");
        if (e.getHealth() == 0) {
            System.out.println("Winner is " + c.getName());
        } else if (c.getHealth() == 0) {
            System.out.println("Winner is " + e.getName());
        }


    }

    private static boolean turnOrder(Character c, Enemy e) {
        if (c.getSpeed() > e.getSpeed()) {
                return true;
            } else if (c.getSpeed() > e.getSpeed()) {
                //Math.random to generate a number from 0-1, making the turn order a fifty-fifty chance for either to move first
                if (Math.random() >= 0.5) {
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }
    } 
}
