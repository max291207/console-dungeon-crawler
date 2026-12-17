public class Dungeon {
    
    Room room = new Room();
    Combat combat = new Combat();

    public void enter(){

        System.out.println("Entering the dungeon...");
        boolean running = true;

        while (running) {

            room.generateRoom();
            combat.initiateCombat();

            System.out.println("""
                What will you do?
                1. Next Room
                2. Inventory
                3. Exit
                """);
        }
    }

}
