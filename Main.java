import java.util.concurrent.ThreadLocalRandom;;

public class Main {

    public static void main(String[] args) {

        int[] numeros = {0, 1, 2};

        int chance_Attack = numeros[ThreadLocalRandom.current().nextInt(numeros.length)];

        //int chance_Attack = 0;

        Enemy Enemy = new Enemy(null, 0, chance_Attack);

        Enemy.action_character();
    }

}
