import java.util.Scanner;

/**
 * Runs a battle between the human player and the enemy.
 *
 * The battle loop is provided. Each fighter's turn happens in takeTurn(), which
 * has one
 * labeled hook per step. Teams add their code only at their own hooks.
 */
public class Battle {

    private Player player; // the human, who types choices
    private Player enemy; // the computer, which picks at random
    private Scanner input;
    private int roundNumber;
    // TODO: Battle has a Screen to handle UI
    private Screen screen;

    public Battle(Player player, Player enemy) {
        Utility.validateNotNull(player);
        Utility.validateNotNull(enemy);
        this.player = player;
        this.enemy = enemy;
        this.input = new Scanner(System.in);
        this.roundNumber = 1;
        this.screen = new Screen(player, enemy);
    }

    /** Runs rounds until one Character faints, then announces the winner. */
    public void start() {
        System.out.println(player.getName() + " vs. " + enemy.getName() + "!");

        while (!isOver()) {
            System.out.println("\n========== ROUND " + roundNumber + " ==========");
            // System.out.print(player.getCharacter());
            // System.out.print(enemy.getCharacter());
            screen.render();
            Screen.pause(90);
            if (playerGoesFirst()) {
                takeTurn(player, enemy, true);
                if (!isOver()) {
                    takeTurn(enemy, player, false);
                }
            } else {
                takeTurn(enemy, player, false);
                if (!isOver()) {
                    takeTurn(player, enemy, true);
                }
            }
            roundNumber++;
        }

        // TODO (Sprite): render screen
        System.out.println("\nBattle over!");
        System.out.println("The winner is " + getWinner().getName() + "!");
    }

    /**
     * One fighter's turn.
     * 
     * @param attacker the Player whose turn it is
     * @param defender the other Player
     * @param isHuman  true for the human player, false for the enemy
     */
    private void takeTurn(Player attacker, Player defender, boolean isHuman) {
        Character user = attacker.getCharacter();
        Character target = defender.getCharacter();
        // TODO (Sprite): render screen
        System.out.println("\n-- " + user.getName() + "'s turn --");

        // STEP 1 (StatusEffect team): call user.canAct(). If it returns false, the turn
        // is skipped.

        boolean canAct = user.canAct();


        if(!canAct) {
            return;
        }

        // STEP 2 (StatusEffect team): if user fainted from status damage, end the turn
        // here.

        if (user.isFainted()) {
            return;
        }

        if (isHuman) {
            System.out.println("You may choose to attack the opponent or to use an item. Type '1' for the first option and '2' for the second.");
            int option = 0; //then if option != our choices, it will continue to loop
            do {
                option = input.nextInt();
                if(option == 1){
                    System.out.println("You have chosen to attack the opponent.");
                }else if(option == 2){
                    System.out.println("You have chosen to use an item.");
                }else{
                    System.out.println("You must enter a valid option");
                }
            } while (option < 1 || option > 2);
            

            // STEP 3 (UsableItem team): the human chooses 1) Attack or 2) Item.
            // The enemy always attacks. Until this is written, everyone attacks.
            
            // STEP 4 (Move team): show the three moves, the human picks one (the enemy
            // picks
            // at random), then call move.execute(user, target).

            if (option == 1) {
                System.out.println(attacker.getCharacter().getMove(1).toString());
                System.out.println(attacker.getCharacter().getMove(2).toString());
                System.out.println(attacker.getCharacter().getMove(3).toString());
                System.out.println("Choose your move! (1, 2, or 3)");
                int moveChoice = input.nextInt();
                Utility.validateInRange(moveChoice, 1, 3);
                attacker.getCharacter().getMove(moveChoice).execute(attacker.getCharacter(), defender.getCharacter());
            } 
            else if (option == 2) { //TODO: Make this work for all null items
                if (attacker.getItem(1) != null) {
                    System.out.println(attacker.getItem(1).getName());
                }
                else { System.out.println("Slot 1 Empty");}
                if (attacker.getItem(2) != null) {
                    System.out.println(attacker.getItem(2).getName());
                }
                else { System.out.println("Slot 2 Empty");}
                if (attacker.getItem(3) != null) {
                System.out.println(attacker.getItem(3).getName());
                }
                else {System.out.println("Slot 3 Empty");}
                System.out.print("Choose an Item Slot: ");
                
                int itemChoice = 0;
                do {
                    itemChoice = input.nextInt();
                    if (itemChoice < 1 || itemChoice > 3) {System.out.print("Pick a valid item: ");}

                } while (itemChoice < 1 || itemChoice > 3);

                if (attacker.getItem(itemChoice) != null) {
                    attacker.getItem(itemChoice).use(attacker.getCharacter());
                }
            }
        }
        else { //Enemy attacks!
            int computerChoice = (int) (Math.random()*3 + 1);
            attacker.getCharacter().getMove(computerChoice).execute(attacker.getCharacter(), defender.getCharacter());
        }
        
    }

    /** True if the player's Character is faster. A tie is a coin flip. */
    private boolean playerGoesFirst() {
        int playerSpeed = player.getCharacter().getSpeed();
        int enemySpeed = enemy.getCharacter().getSpeed();
        if (playerSpeed > enemySpeed) {
            return true;
        } else if (playerSpeed < enemySpeed) {
            return false;
        } else {
            return Math.random() < 0.5;
        }
    }

    /** True when either Character has fainted. */
    public boolean isOver() {
        return player.getCharacter().isFainted() || enemy.getCharacter().isFainted();
    }

    /**
     * The Player whose Character is still standing, or null if the battle isn't
     * over.
     */
    public Player getWinner() {
        if (enemy.getCharacter().isFainted()) {
            return player;
        } else if (player.getCharacter().isFainted()) {
            return enemy;
        }
        return null;
    }
}
