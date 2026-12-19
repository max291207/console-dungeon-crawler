public abstract class Character {
    private String name;
    private int health;
    private int damage;
    private int speed;

    public Character(String name, int health, int damage, int speed) {
        this.name = name;
        this.health = health;
        this.damage = damage;
        this.speed = speed;
    }

    public void takeDamage(int damage) {
        setHealth(getHealth() - damage);
    }

    //getters
    public String getName() {
        return name;
    }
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
    public int setHealth(int health) {
        if(health>=0){
            this.health = health;
        }
        else{
            this.health = 0;
        }
        return health;
    }
    public int setDamage(int damage) {
        this.damage = damage;
        return damage;
    }
    public int setSpeed(int speed) {
        this.speed = speed;
        return speed;
    }
    
}
