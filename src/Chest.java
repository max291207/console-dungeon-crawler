public class Chest {
    
    private int silver;

    Chest(int silver){
        this.silver = silver;
    }

    public void openChest(Player player) {
        System.out.printf("You found %d Silver in the Chest.\n", silver);
        player.getInventory().addSilver(silver);
        System.out.printf("Silver: %d\n\n", player.getInventory().getSilver());
    }

    //getters
    public int getSilver() {
        return silver;
    }
}
