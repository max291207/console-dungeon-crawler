public class Dungeon {

    private Player player;
    private Room room;
    private Combat combat;
    private boolean exploring;

    Dungeon(Player player) {
        this.player = player;
        this.room = new Room();
        this.combat = new Combat();
        this.exploring = true;

    }

    public void enter() {

        room.setRoomNum(0);
        // starting loop
        while (exploring && player.getHealth() > 0) {

            room.incrementRoomNum();
            System.out.println("Room #" + room.getRoomNum());
            room.generateRoom();

            if (room.getMonster() != null) {
                System.out.println("A " + room.getMonster().getName() + " has appeared!");
            }
            if (room.getChest() != null) {
                System.out.println("There is a Chest!\n");
            }
            if (room.getMonster() == null && room.getChest() == null) {
                System.out.println("Nothing here.\n");
            }

            if (room.getMonster() != null) {

                boolean escaped = combat.initiateCombat(player, room.getMonster());
                if (escaped) {
                    break;
                }

                if (player.getHealth() <= 0) {
                    exploring = false;
                    player.getInventory().setSilver(0);
                    break;
                }
            }
            if (room.getChest() != null) {
                room.getChest().openChest(player);
            }

            boolean repeat = true;
            while (repeat) {
                System.out.print("""
                        What will you do?
                        1. Next Room
                        2. Inventory
                        0. Exit Dungeon
                        Your Choice: """);

                int choice = Utils.getIntInput();
                System.out.println();

                switch (choice) {
                    case 1 -> repeat = false;
                    case 2 -> player.getInventory().openInventory(player);
                    case 0 -> {
                        System.out.println("Exiting Dungeon \n");
                        repeat = false;
                        exploring = false;
                    }
                    default -> System.out.println("Invalid Option.\n");
                }
            }
        }
    }

    // getters
    public Room getRoom() {
        return room;
    }

    public void setExploring(boolean exploring) {
        this.exploring = exploring;
    }
}
