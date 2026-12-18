public class Monster extends Character{
    
    private String name;
    Monster(String name, int health, int damage, int speed){
        this.name = name;
        super(health, damage, speed);
    }

    //getters
    public String getName() {
        return name;
    }
}
