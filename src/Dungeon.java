public class Dungeon {

    private static Room room = new Room();
    private static Player player = new Player(100, 20, 40);
    //static Combat combat = new Combat();

    public void enter(){

        System.out.println("Entering the dungeon...");
        boolean running = true;

        while (running || player.getHealth()!=0) {

            room.generateRoom();
            if(room.getMonster() != null){
                //combat.initiateCombat();
                //if(survived == false){break;}
            }
            if(room.getChest() != null){

            }
            

            System.out.println("""
                What will you do?
                1. Next Room
                2. Inventory
                3. Exit
                """);
        }
    }

    //getters
    public static Player getPlayer() {
        return player;
    }
    public static Room getRoom() {
        return room;
    }
}
