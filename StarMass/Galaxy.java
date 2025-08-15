import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Galaxy {
    private List<CelestialObject> celestialObjects;
    
    public Galaxy() {
        this.celestialObjects = new ArrayList<>();
    }
    
    public List<CelestialObject> getCelestialObjects() {
        return celestialObjects;
    }
    
    public void addCelestialObject(CelestialObject celestialObject) {
        celestialObjects.add(celestialObject);
    }
    
    public Map<String, Integer> computeMassRepartition() {
        Map<String, Integer> massRepartition = new HashMap<>();
        
        // Initialize the map with the three categories
        massRepartition.put("Star", 0);
        massRepartition.put("Planet", 0);
        massRepartition.put("Other", 0);
        
        // Calculate mass for each category based on object type
        for (CelestialObject obj : celestialObjects) {
            String className = obj.getClass().getSimpleName();
            int currentMass = obj.getMass();
            
            if (className.equals("Star")) {
                massRepartition.put("Star", massRepartition.get("Star") + currentMass);
            } else if (className.equals("Planet")) {
                massRepartition.put("Planet", massRepartition.get("Planet") + currentMass);
            } else {
                massRepartition.put("Other", massRepartition.get("Other") + currentMass);
            }
        }
        
        return massRepartition;
    }
}