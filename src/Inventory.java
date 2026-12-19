import java.util.ArrayList;

public class Inventory {
    
    private int silver = 1000;
    ArrayList<Consumable> consumables;

    public int getSilver() {
        return silver;
    }
    public void addSilver(int silver) {
        this.silver += silver;
    }
    public void displayInventory() {
        System.out.println("INVENTORY\n");
        System.out.println("Silver: " + silver);
        
        System.out.println();
    }

    public void setSilver(int silver) {
        if(silver>0){
            this.silver = silver;           
        }
        else {
            this.silver = 0;
        }
    }

    public void displayConsubales(){
        System.out.println("Consumables:");
        for(Consumable consumable : consumables) {
            System.out.printf("%s : %d \n", consumable.getName(), consumable.getCost());
        }
    }
}
