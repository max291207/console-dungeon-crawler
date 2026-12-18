public class Room {
    private static int roomNum;
    private Monster monster;
    private Chest chest;
    
    WeightRandomiser wtRandomiser = new WeightRandomiser();

    static Monster[] monsters = {
        null,
        new Monster("Goblin", 40, 10, 30),
        new Monster("Hound", 70, 20, 60),
        new Monster("Orc", 120, 30, 20)
    };

    static int[] monsterWts = {30, 35, 25, 10};

    static Chest[] chests = {
        null,
        new Chest(10),
        new Chest(20),
        new Chest(30),
        new Chest(40),
        new Chest(50),
        new Chest(60),
        new Chest(70),
        new Chest(80),
        new Chest(90),
        new Chest(100)
    };
    static  int[] chestWts = {50, 100, 90, 80, 70, 60, 50, 40 ,30, 20 ,10};

    public void generateRoom() {
        monster = wtRandomiser.pickWeighted(monsters, monsterWts);
        chest = wtRandomiser.pickWeighted(chests, chestWts);

        if(monster!=null){
            System.out.println("A " + monster.getName() + " has appeared!");
        }
        if(chest!=null){
            System.out.println("There is a Chest!");
        }
        if(monster == null && chest==null){
            System.out.println("Nothing here.");
        }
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
    public static void incrementRoomNum(){
        roomNum++;
    }
}

