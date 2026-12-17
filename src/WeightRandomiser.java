import java.util.Random;

public class WeightRandomiser {
    
    public <T> T pickWeighted(T[] entities, int[] weights){

        Random random = new Random();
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
