import java.util.ArrayList;

public class Shop {
    
    private ArrayList<Consumable> consumables;

    public void enter() {
        boolean shopping = true;

        while(shopping) {
            System.out.println("""
                SHOP
                1. Consumables
                2. Artifacts
                3. Sell
                0. Exit Shop
                Your Choice: """);
    
            int choice = Utils.getIntInput();
            System.out.println();

            switch (choice) {
                //case 1 -> buyConsumables(Player player);
                //case 2 -> buyArtifacts(Player player);
                //case 3 -> sell(Player player);
                case 0 -> {
                    System.out.println("Exiting Shop..."); 
                    shopping = false;
                }
                default -> System.out.println("Invalid Input.");
                    
            }
        }
    }
    public void buyConsumables(Player player) {

    }
}
