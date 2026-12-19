public class Combat {

    public boolean initiateCombat(Player player, Monster monster) { //returns true if player had escaped

        boolean endCombat = false;
        while(!endCombat) {
            System.out.print("""
                What will you do?
                1. Attack
                2. Escape
                Your Choice: """);

            int choice = Utils.getIntInput();
            System.out.println();

            switch(choice) {
                case 1 -> {
                    if(player.getSpeed() > monster.getSpeed()) {
                        endCombat = attack(player, monster);
                    }
                    else {
                        endCombat = attack(monster, player);
                    }
                    if(player.getHealth() <= 0) {
                        return false;
                    }
                }
                case 2 -> {
                    System.out.println("Escaping...\n");
                    //endCombat = true;
                    return true;
                }
                default -> System.out.println("Invalid input.\n");
            }

        }
        return false; //if player escaped, it will return true, and this line wont even run. so false.
    }
    public boolean attack(Character fastChar, Character slowChar) {

        slowChar.takeDamage(fastChar.getDamage());
        System.out.printf("%s hit the %s\n", fastChar.getName(), slowChar.getName());

        if (slowChar.getHealth() <= 0) {
            System.out.printf("%s was defeated!\n\n", slowChar.getName());
            return true;
        }
        else {
            System.out.printf("%s Health: %d\n\n", slowChar.getName(), slowChar.getHealth());
            
            fastChar.takeDamage(slowChar.getDamage());
            System.out.printf("%s hit %s. \n", slowChar.getName(), fastChar.getName());

            if (fastChar.getHealth() <= 0) {
                System.out.printf("%s has been defeated.\n\n", fastChar.getName());
                return true;
            }
            else {
                System.out.printf("%s health : %d\n\n", fastChar.getName(), fastChar.getHealth());
            }
        }
        return false;
    }
}
