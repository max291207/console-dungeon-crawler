public class Main {
    public static void main(String args) {
        
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("""
                What will you do? Traveller.
                1. Enter Dungeon
                2. Enter Shop
                3. Enter Armory
                4. Exit Game
            """);
        
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    Dungeon dungeon = new Dungeon();
                    dungeon.enter();
                }
                case 2 -> {

                }
            }
        }
    }
}
