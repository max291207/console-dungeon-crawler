public abstract class Character {
    
    private int health;
    private int damage;
    private int speed;

    public Character(int health, int damage, int speed) {
        this.health = health;
        this.damage = damage;
        this.speed = speed;
    }

    public void takeDamage(int damage) {
        health -= damage;
    }

    //getters
    public int getHealth() {
        return health;
    }
    public int getDamage() {
        return damage;
    }
    public int getSpeed() {
        return speed;
    }
    //setters
    public void setHealth(int health) {
        if(health>=0){
            this.health = health;
        }
        else{
            this.health = 0;
        }
    }

}
