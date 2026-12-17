public class Monster extends Character{
    
    String name;
    Monster(String name, int health, int damage, int speed){
        this.name = name;
        super(health, damage, speed);
    }
}
