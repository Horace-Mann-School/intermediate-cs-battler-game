import java.util.Scanner;

public class Battle {
    private Scanner kb;

    public Battle() {
        kb = new Scanner(System.in);
    }

    // battle method
    // the code checks to see who has a higher speed and then whoever is faster attacks first. if the speeds are the same it's a 50/50 chance.
    // when it's the player's turn the code asks the player to input an attack which we can use later.
    public void battle(Character c, Enemy e) {
        int turn = 1;

        int c_speed = c.getSpeed();
        int e_speed = e.getSpeed();

        int c_health = c.getHealth();
        int e_health = e.getHealth();

        System.out.println(c_health);
        System.out.println(e_health);

        // battle loop
        while (c_health > 0 && e_health > 0) {
            if (c_speed > e_speed) {
                turn = 1;
            } else if (e_speed > c_speed) {
                turn = 0;
            } else {
                turn = (int) (Math.random());
            }

            if (turn == 1) {
                System.out.print("Enter an attack option: ");
                String attack = kb.nextLine();
                c.attackEnemy(e);

                e.attackCharacter(c);
            } else {
                e.attackCharacter(c);

                System.out.print("Enter an attack option: ");
                String attack = kb.nextLine();
                c.attackEnemy(e);
            }
            c_health = c.getHealth();
            e_health = e.getHealth();

            System.out.println(c_health);
            System.out.println(e_health);
        }
    }
}