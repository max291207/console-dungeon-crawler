import java.util.HashMap;

public class Consumable extends Item {

    private int count;

    Consumable(String name, int cost, HashMap<String, Integer> affectedStats, int count, boolean inShop) {
        super(name, cost, affectedStats, inShop);
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public void addToCount(int number) {
        count += number;
    }

    public void setCount(int count) {
        if (count >= 0) {
            this.count = count;
        } else {
            this.count = 0;
        }
    }

    public void use(Player player) {
        if (count == 0) {
            System.out.printf("Ran out of %s\n", getName());
        } else {
            System.out.printf("Used %s.\n", getName());
            count--;
            for (String stat : getAffectedStats().keySet()) {
                System.out.printf("%s : %d -> %d\n\n",
                        Utils.capitalize(stat),
                        player.getStat(stat),
                        player.modifyStat(stat, getAffectedStats().get(stat)));
            }
        }
    }
}