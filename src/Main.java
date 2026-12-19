import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Player player = new Player("Player", 100, 20, 40);

        boolean running = true;
        while (running) {
            player.setHealth(player.getMaxHealth());
            System.out.printf("""
                    What will you do? Traveller.
                    1. Enter Dungeon
                    2. Inventory
                    3. Enter Shop
                    4. Enter Armory
                    0. Exit Game
                    Your choice :  """);

            int choice = Utils.getIntInput();
            System.out.println();

            switch (choice) {
                case 1 -> {
                    System.out.println("Entering Dungeon...\n");
                    Dungeon dungeon = new Dungeon(player);
                    dungeon.enter();
                }
                case 2 -> player.getInventory().openInventory(player);
                case 3 -> {
                    System.out.println("Entering Shop...\n");
                    // Shop shop = new Shop();
                    // shop.enter();
                }
                case 4 -> {
                    System.out.println("Entering Armory...\n");
                    // Armory armory = new Armory();
                    // armory.enter();
                }
                case 0 -> {
                    System.out.println("Exiting game...\n");
                    running = false;
                }
                default -> System.out.println("Invalid Option.\n");
            }
        }
        scanner.close();
    }
}