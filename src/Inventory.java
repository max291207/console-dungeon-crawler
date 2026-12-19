import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {

    private int silver = 1000;
    private ArrayList<Consumable> consumables = new ArrayList<>(List.of(
            new Consumable("Potion", 20, new HashMap<>(Map.of("health", 20)), 10, true)));

    public int getSilver() {
        return silver;
    }

    public void setSilver(int silver) {
        if (silver > 0) {
            this.silver = silver;
        } else {
            this.silver = 0;
        }
    }

    public void addSilver(int silver) {
        this.silver += silver;
    }

    public void openInventory(Player player) {
        System.out.println("INVENTORY\n");
        System.out.println("Silver: \n" + silver);

        boolean viewing = true;
        while (viewing) {
            System.out.print("""
                    SHOP
                    1. Consumables
                    2. Artifacts
                    3. Gear
                    0. Exit Inventory
                    Your Choice: """);

            int choice = Utils.getIntInput();
            System.out.println();

            switch (choice) {
                case 1 -> chooseConsumables(player);
                // case 2 -> chooseArtifacts(player);
                // case 3 -> chooseGear(player);
                case 0 -> {
                    System.out.println("Exiting Inventory...");
                    viewing = false;

                }
                default -> System.out.println("Invalid choice.");
            }
        }
        System.out.println();
    }

    public void chooseConsumables(Player player) {
        boolean viewing = true;

        while (viewing) {
            if (consumables.size() > 0) {
                System.out.println("Consumables:");
                int i = 1;

                for (Consumable consumable : consumables) {
                    System.out.printf("%d. (%d) %s : %d \n", i, consumable.getCount(), consumable.getName(),
                            consumable.getCost());
                    i++;
                }
                System.out.print("0. Exit Consumables \nYour Choice :");

                int choice = Utils.getIntInput();
                System.out.println();

                if (choice > 0 && choice <= consumables.size()) {
                    consumables.get(choice - 1).use(player);
                } else if (choice == 0) {
                    viewing = false;
                } else {
                    System.out.println("Invalid choice.\n");
                    continue;
                }
            } else {
                System.out.println("Out of Consumables.\n");
                break;
            }
        }
    }
}
