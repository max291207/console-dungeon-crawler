import java.util.Map;
import java.util.HashMap;

public class ItemCatalog {

    public static final Consumable[] consumables = {
            new Consumable("Potion", 20, new HashMap<>(Map.of("health", 20)), 0, true),
            new Consumable("Potent Potion", 70, new HashMap<>(Map.of("health", 50)), 0, true)
    };

}
