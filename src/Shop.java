import java.util.ArrayList;

public class Shop {

    private ArrayList<Consumable> consumables;

    public void enter(Player player) {
        boolean shopping = true;

        while (shopping) {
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
                case 1 -> buyConsumables(player);
                // case 2 -> buyArtifacts(Player player);
                // case 3 -> sell(Player player);
                case 0 -> {
                    System.out.println("Exiting Shop...");
                    shopping = false;
                }
                default -> System.out.println("Invalid choice.");

            }
        }
    }

    private void buyConsumables(Player player) {
        boolean viewing = true;

        while (viewing) {
            if (consumables.size() > 0) {
                System.out.println("Consumables:");
                int i = 1;
                for (Consumable consumable : consumables) {
                    System.out.printf("%d. %s : %d \n", i, consumable.getName(), consumable.getCost());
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

    public ArrayList<Consumable> getConsumables() {
        return consumables;
    }

    public void addToConsumablesStock(Consumable consumable) {
        consumables.add(consumable);
    }
}
