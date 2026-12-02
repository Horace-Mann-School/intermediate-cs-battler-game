import java.util.Scanner;

public class Battle {
    // initializes new scanner as instance var
    private Scanner kb;

    public Battle() {
        kb = new Scanner(System.in);
    }

    public void scannerTest() {
        // method scanerTest() asks user to input
        System.out.print("Proceed battle? ");
        String option = kb.nextLine();
        System.out.print("Answer entered was: " + option);
    }

    public void battlePokemon(Enemy enemy, Character character) {
        // battlePokemon method, input enemy and character
        //gets speeds and sets it to a int that's easier to acess
        int cspeed = character.getSpeed(); 
        int espeed = enemy.getSpeed();
        // string array of health bars
        String[] ecbar = { "🟩🟩🟩🟩🟩", "🟩🟩🟩🟩", "🟨🟨🟨", "🟥🟥", "🟥" };
        // prints out dashboard
        System.out.println("|Go, " + character.getName() + "! \t\t\t\t|Go, " + enemy.getName() + "!");
        System.out.println("|\t\t\t\t\t\t|\n|💎Character Health: " + character.getHealth() + "\t\t\t|👻Enemy Health: "
                + enemy.getHealth() + "\n🟩🟩🟩🟩🟩\t\t\t\t\t🟩🟩🟩🟩🟩");
                //health bar always starts at full
                //while loop holds as long as they are both alive
        while (character.getHealth() >= 0 && enemy.getHealth() >= 0) {
            // speeds to see who attacks first
            if (cspeed > espeed) {
                character.attackEnemy(enemy);
                enemy.attackCharacter(character);
            } else if (espeed > cspeed) {
                enemy.attackCharacter(character);
                character.attackEnemy(enemy);
            } else { // Math.random refers to random in math class
                if (Math.random() > 0.5) {
                    //50/50 chance that either will attack first
                    character.attackEnemy(enemy);
                    enemy.attackCharacter(character);
                } else {
                    enemy.attackCharacter(character);
                    character.attackEnemy(enemy);
                }
            }
            //initialize index in the array that corresponds to a certain health
            int i = 0;
            int j = 0;
            // update array index according to health

            if (character.getHealth() >= 80) {
                i = 0;
            } else if (character.getHealth() >= 60) {
                i = 1;
            } else if (character.getHealth() >= 40) {
                i = 2;
            } else if (character.getHealth() >= 20) {
                i = 3;
            } else if (character.getHealth() >= 0) {
                i = 4;
            }

            if (enemy.getHealth() >= 80) {
                j = 0;
            } else if (enemy.getHealth() >= 60) {
                j = 1;
            } else if (enemy.getHealth() >= 40) {
                j = 2;
            } else if (enemy.getHealth() >= 20) {
                j = 3;
            } else if (enemy.getHealth() >= 0) {
                j = 4;
            }
            // prints out dashboard
            if (ecbar[i] == "🟩🟩🟩🟩🟩" || ecbar[i] == "🟩🟩🟩🟩") {
                System.out.println("\n|💎Character Health: " + character.getHealth() + "\t\t\t\t|👻Enemy Health: "
                        + enemy.getHealth() + "\n" + ecbar[i] + "\t\t\t\t\t" + ecbar[j]);
                System.out.println("STATUS: " + (character.getisAlive() ? "✅ALIVE\t\t\t\t\t|" : "💀DEFEATED\t\t\t|")
                        + "STATUS: " + (enemy.getisAlive() ? "✅ALIVE\t\t\t\t\t" : "💀DEFEATED\t\t\t"));
            } else {
                System.out.println("\n|💎Character Health: " + character.getHealth() + "\t\t\t\t|👻Enemy Health: "
                        + enemy.getHealth() + "\n" + ecbar[i] + "\t\t\t\t\t\t" + ecbar[j]);
                System.out.println("STATUS: " + (character.getisAlive() ? "✅ALIVE\t\t\t\t\t|" : "💀DEFEATED\t\t\t\t|")
                        + "STATUS: " + (enemy.getisAlive() ? "✅ALIVE\t\t\t\t\t" : "💀DEFEATED\t\t\t"));
            }
            // calls scanner and asks for input here
            scannerTest();
            // declares who won after loop ends
            if (character.getHealth() <= 0) {
                System.out.println(
                        "\nYOU LOSE!! 👿 \n🌟🌟🌟🌟🌟🌟🌟🌟THE WINNER IS: " + enemy.getName() + "!🌟🌟🌟🌟🌟🌟🌟🌟");
                return;
            } else if (enemy.getHealth() <= 0) {
                System.out.println(
                        "\nYOU WIN!! 🏆\n🌟🌟🌟🌟🌟🌟🌟🌟THE WINNER IS: " + character.getName() + "!🌟🌟🌟🌟🌟🌟🌟🌟");
                return;
            }
        }
    }

}