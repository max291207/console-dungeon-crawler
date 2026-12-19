import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Utils {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();
    private Utils(){}

    public static int getIntInput() {
        while(true) {
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                return choice;
            }
            catch(InputMismatchException e) {
                System.out.println("Invalid Input. Enter Integer.\n");
                scanner.nextLine();
            }
        }
    }

    public static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    public static <T> T pickWeighted(T[] entities, int[] weights){
        
        int totalWeight = 0;

        for(int weight : weights){
            totalWeight += weight;
        }

        int randomInt = random.nextInt(totalWeight);

        int sumWeight = 0;
        for (int i=0; i<weights.length; i++) {
            sumWeight += weights[i];
            if (randomInt < sumWeight) {
                return entities[i];
            }
        }
        return null;
    }
}
