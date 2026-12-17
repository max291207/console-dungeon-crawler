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
}
