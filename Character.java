public class Character {

    //private String name; // Character's name
    //private int life; //character's amount of life
    //private int defence; //character amount of defense
    private String name_attack; // Name of the attack of the character
    private int damage; // Value of the damage of the character
    private int chance_action; // Chance of attack of the character

  
    //### ATRIBUTO DE VIDA ###
      
     /*public void setName(String name){
     this.name = name;
     }

     public String getName(){
     return this.name;
     }

    //### ATRIBUTO DE VIDA ###
      
     public void setlife(int life){
     this.life = life;
     }

     public int getlife(){
     return this.life;
     }
     
     
    // ### ATRIBUTO DE DEFESA ####
      
     public void setDefense(int defense){
        this.defence = defense;
     }
     
     public int getDefense(){
        return this.defence;
     } */
    
    // ### ATRIBUTO NOME DO ATAQUE ####

    public void setName_Attack(String Name_Attack) {
        this.name_attack = Name_Attack;
    }

    public String getName_Attack() {
        return this.name_attack;
    }

    // ### DANO DO ATAQUE ###

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getDamage() {
        return this.damage;
    }

    // ### CHANCE DE ACONTECER ALGUMA AÇÃO ###

    public void setChance_Action(int chance_Action) {
        this.chance_action = chance_Action;
    }

    public int getChance_Attack() {
        return this.chance_action;
    }

    // ### AÇÃO DO PERSONAGEM ###

    public void action_character() {

    }

}