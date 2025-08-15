import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Galaxy {
    private static List<CelestialObject> celestialObjects;

    public Galaxy() {
        celestialObjects = new ArrayList<CelestialObject>();
    }

    public List<CelestialObject> getCelestialObjects() {
        return celestialObjects;
    }

    public static void addCelestialObject(CelestialObject obj) {
        celestialObjects.add(obj);
    }

    public static Map<String, Integer> computeMassRepartition() {
        Map<String, Integer> test = new HashMap<>();
        int planetMass = 0;
        int StarMass = 0;
        int otherMass = 0;
        test.put("Planet", planetMass);
        test.put("Star", StarMass);
        test.put("Other", otherMass);

        for (CelestialObject t : celestialObjects) {
            // System.out.println(t.getClass());
            if (t.getClass().toString().equals("class Planet")) {
                planetMass += t.getMass();
                test.put("Planet", planetMass);
            } else if (t.getClass().toString().equals("class Star")) {
                StarMass += t.getMass();
                test.put("Star", StarMass);
            } else {
                otherMass += t.getMass();
                test.put("Other", otherMass);
            }
        }
        return test;
    }
}