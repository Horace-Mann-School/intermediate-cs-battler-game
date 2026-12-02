
public class Runner {
     public static void main(String[] args) {
        //creating character and enemy
        Character metagross = new Character(
"Metagross",
            100,
            5.9,
            10,
            "Defender",
            20,
            8
        );
        Enemy articuno = new Enemy(
            "Articuno",
            100,
            23.5,
            20,
            "Attacker",
            18,
            true,
            10
        );
        //calling battle method
        Battle fight = new Battle();
        fight.battlePokemon(articuno, metagross);
        
        // System.out.println(metagross);
        // System.out.println(articuno);

    }

    }