public class Player extends Character {
    
    private Inventory inventory = new Inventory();

    Player(int health, int damage, int speed){
        super(health, damage, speed);
    }
}
