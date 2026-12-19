public class Player extends Character {

    private Inventory inventory;
    private int maxHealth;

    Player(String name, int health, int damage, int speed) {
        super(name, health, damage, speed);
        this.inventory = new Inventory();
        this.maxHealth = 100;
    }

    // getters
    public Inventory getInventory() {
        return inventory;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    // getting stat
    public int getStat(String stat) {
        return switch (stat) {
            case "health" -> getHealth();
            case "damage" -> getDamage();
            case "speed" -> getSpeed();
            default -> -1;
        };
    }

    public int modifyStat(String stat, int value) {
        return switch (stat) {
            case "health" -> {
                if (getHealth() + value > getMaxHealth()) {
                    yield setHealth(getMaxHealth());

                } else {
                    yield setHealth(getHealth() + value);
                }
            }
            case "damage" -> setDamage(getDamage() + value);
            case "speed" -> setSpeed(getSpeed() + value);
            default -> -1;
        };
    }
}
