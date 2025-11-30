public class Enemy extends Character {

    //private int experience_drop;

    /*Enemy(String name_Enemy, int life_Enemy, int defense_Enemy, String name_Attack_Enemy, int damage_Enemy, int chance_Action_Enemy, int experience_Drop_Enemy){

        super.setName(name_Attack_Enemy);
        super.setlife(life_Enemy);
        super.setDefense(defense_Enemy);
        super.setName_Attack(name_Attack_Enemy);
        super.setDamage(damage_Enemy);
        super.setChance_Action(chance_Action_Enemy);

        this.experience_drop = experience_Drop_Enemy;

    }*/

    Enemy(String name_Attack_Enemy, int damage_Enemy, int chance_Action_Enemy){

        super.setName_Attack(name_Attack_Enemy);
        super.setDamage(damage_Enemy);
        super.setChance_Action(chance_Action_Enemy);

        //this.experience_drop = experience_Drop_Enemy;

    }

    public void attack_1() {
        super.setName_Attack("Paulada na cabeça \n");
        super.setDamage(50);
        System.out.println(super.getName_Attack() + super.getDamage() + " de Dano físico");
    }

    public void attack_2() {
        super.setName_Attack("Socão na cara \n");
        super.setDamage(30);
        System.out.println(super.getName_Attack() + super.getDamage() + " de Dano físico");
    }

    public void attack_3() {
        super.setName_Attack("Bicuda \n");
        super.setDamage(35);
        System.out.println(super.getName_Attack() + super.getDamage() + " de Dano físico");
    }

    @Override

    public void action_character() {
        if (super.getChance_Attack() == 0) {

            this.attack_1();

        } else if (super.getChance_Attack() == 1) {

            this.attack_2();

        } else {

            this.attack_3();

        }
    }

}