
import java.util.Scanner;

public class Battle {
    private Scanner kb;
    private int turnCount;
 // initializes the scanner and starts the round at 1
    public Battle() {
        kb = new Scanner(System.in);
        turnCount = 1;
    }

    public void scannerTest() {
        System.out.print("Enter an option: ");
        int option = kb.nextInt();
        System.out.print("Option entered was " + option);
    }
// runs the battle between the character (c) and enemy (e)
    public void battle(Character c, Enemy e) {
        System.out.println("Battle start!: " + c.getName() + " vs. " + e.getName() + "⚡️⚡️⚡️");

        status(c, e);
  // Continues the battle until either the character or enemy runs out of health
        while (c.getHealth() > 0 && e.getHealth() > 0) {
            System.out.println("\n- Round " + turnCount + " -");

            // the character attacks first if its speed is equal to or greater than the enemy's
            if (c.getSpeed() >= e.getSpeed()) {
                System.out.print("Type anything and press Enter for " + c.getName() + "'s attack 🥊: ");
                kb.nextLine();
                c.attackEnemy(e);

                // teh enemy only attacks if it still has health remaining
                if (e.getHealth() > 0) {
                    System.out.print("Type anything and press Enter for " + e.getName() + "'s attack 🥊: ");
                    kb.nextLine();
                    e.attackCharacter(c);
                }
            } else {
                // enemy attacks first if its speed is greater than the character's
                System.out.print("Type anything and press Enter for " + e.getName() + "'s attack 🥊: ");
                kb.nextLine();
                e.attackCharacter(c);

                // character only attacks if it still has health remaining
                if (c.getHealth() > 0) {
                    System.out.print("Type anything and press Enter for " + c.getName() + "'s attack 🥊: ");
                    kb.nextLine();
                    c.attackEnemy(e);
                }
            }

            printStatus(c, e);
            turnCount++;
        }

        System.out.println("\nBattle Over!");
// simply determines the winner based on which character still has health
        if (c.getHealth() > 0) {
            System.out.println(c.getName() + " wins!~ 🎉⭐️🎉⭐️");
        } else {
            System.out.println(e.getName() + " wins! 😈👹😈👹");
        }
    }

    public void status(Character c, Enemy e) {
        System.out.println(c);
        System.out.println(e);
    }

    public int getTurnCount() {
        return turnCount;
    }
// display each health with a different icon depending on their remaining health (if the health is >30 then it displays a green battery, but if it is <30, then a red battery is dispalyed)
    public void printStatus(Character c, Enemy e) {
        if (c.getHealth() >= 30) {
            System.out.println("🔋 " + c.getName() + " Health: " + c.getHealth());
        } else {
            System.out.println("🪫 " + c.getName() + " Health: " + c.getHealth());
        }

        if (e.getHealth() >= 30) {
            System.out.println("🔋 " + e.getName() + " Health: " + e.getHealth());
        } else {
            System.out.println("🪫 " + e.getName() + " Health: " + e.getHealth());
        }
    }
}
