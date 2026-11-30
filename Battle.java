import java.util.Scanner;

/*This battle class manages the battle between the character and enemy
and determines the winner
*/
public class Battle {
    private Scanner kb;


    // scanner object for user input
    public Battle() {
        kb = new Scanner(System.in);
    }

    // asks user to enter and optino using scanner
    public void scannerTest() {
        System.out.print("Enter an option: ");
        String option = kb.nextLine();
        System.out.print("Option entered was " + option);
    }

    /*
     * runs pokemon battle with comparing speeds to
     * determines who goes first then announces winner
     */
    public void battle(Character c, Enemy e) {


        while (c.getHealth() > 0 && e.getHealth() > 0) {

            if (c.getSpeed() >= e.getSpeed()) {

                System.out.println(c.getName() + "Attacks First🗡️");

                kb.nextLine(); // enter to attack;

                c.attackEnemy(e);

                System.out.println(e.getName() + e.getHealth() + "HP remaining");

                if (e.getHealth() > 0) {

                    System.out.println(e.getName() + " attacks");

                    kb.nextLine(); // enter to attack

                    e.attackCharacter(c);

                    System.out.println(c.getName() + c.getHealth() + "HP remaining");
                }
            } else {
                // If the enemy attacks first

                System.out.println(e.getName() + "Attacks First🗡️");

                kb.nextLine(); // enter to attack;

                e.attackCharacter(c);

                System.out.println(c.getName() + c.getHealth() + "HP remaining");

                if (c.getHealth() > 0) {

                    System.out.println(c.getName() + " attacks");

                    kb.nextLine(); // enter to attack

                    c.attackEnemy(e);

                    System.out.println(e.getName() + e.getHealth() + "HP remaining");

                }
            }
        }
        // winner!!
        if (e.getHealth() <= 0) {
            System.out.println(c.getName() + "is the winner!!🥇🏆🥇🏆🥇🏆");

        } else {
            System.out.println(e.getName() + "is the winner!!🥇🏆🥇🏆🥇🏆");

        }
    }
}
