public class Player extends Character {
    
    private Inventory inventory;

    Player(int health, int damage, int speed){
        super(health, damage, speed);
        inventory = new Inventory();
    }

    //getters
    public Inventory getInventory() {
        return inventory;
    }
}
