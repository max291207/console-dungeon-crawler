import java.util.HashMap;

public abstract class Item {

    private int cost;
    private String name;
    private HashMap<String, Integer> affectedStats;
    private boolean inShop;

    Item(String name, int cost, HashMap<String, Integer> affectedStats, boolean inShop) {
        this.name = name;
        this.cost = cost;
        this.affectedStats = affectedStats;
        this.inShop = inShop;
    }

    public int getCost() {
        return cost;
    }

    public String getName() {
        return name;
    }

    public HashMap<String, Integer> getAffectedStats() {
        return affectedStats;
    }

    public boolean getInShop() {
        return inShop;
    }

}
