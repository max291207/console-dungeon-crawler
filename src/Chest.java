public class Chest {
    
    private int silver;

    Chest(int silver){
        this.silver = silver;
    }

    public void openChest(Player player) {
        System.out.println("Found " + silver + " silver.");
        Inventory.silver += silver;
    }

    //getters
    public int getSilver() {
        return silver;
    }
}
