public class Room {
    private int roomNum = 0;
    private Monster monster;
    private Chest chest;

    private static final String[] monsterTypes = {"Goblin", "Wolf", "Orc", null};
    private static final int[] monsterWts = {35, 25, 10, 30};
    
    private static final Integer[] silverCount = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100, 0};
    private static  final int[] silverWts = {100, 90, 80, 70, 60, 50, 40 ,30, 20 ,10, 50};


    public void generateRoom() {
        String monsterType = Utils.pickWeighted(monsterTypes, monsterWts);
        monster = switch (monsterType) {
            case "Goblin" -> new Monster("Goblin", 40, 10, 30);
            case "Wolf" -> new Monster("Wolf", 70, 20, 60);
            case "Orc" -> new Monster("Orc", 120, 30, 20);
            case null, default -> null;
        };

        Integer selectedSilver = Utils.pickWeighted(silverCount, silverWts);
        chest = new Chest(selectedSilver);

        
    }

    //getters
    public int getRoomNum() {
        return roomNum;
    }
    public Monster getMonster() {
        return monster;
    }
    public Chest getChest() {
        return chest;
    }
    
    //methods
    public void incrementRoomNum(){
        roomNum++;
    }
    public void setRoomNum(int roomNum) {
        this.roomNum = roomNum;
    }
}

