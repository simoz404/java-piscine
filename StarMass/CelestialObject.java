public class CelestialObject {
    public double x, y, z;
    private int mass;
    public String name;
    public static double KM_IN_ONE_AU = 150000000;

    public CelestialObject() {
        x = 0.0;
        y = 0.0;
        z = 0.0;
        mass = 0;
        name = "Soleil";
    }

    public CelestialObject(String name1, double x1, double y1, double z1, int m1) {
        x = x1;
        y = y1;
        z = z1;
        mass = m1;
        name = name1;
    }

    public int getMass() {
        return mass;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public String getName() {
        return name;
    }

    public void setMass(int m1) {
        mass = m1;
    }

    public void setX(double x1) {
        x = x1;
    }

    public void setY(double y1) {
        y = y1;
    }

    public void setZ(double z1) {
        z = z1;
    }

    public void setName(String name1) {
        name = name1;
    }

    public static double getDistanceBetween(CelestialObject defaultStar, CelestialObject earth) {
        double distance = java.lang.Math.sqrt(java.lang.Math.pow(earth.x - defaultStar.x, 2)
                + java.lang.Math.pow(earth.y - defaultStar.y, 2) + java.lang.Math.pow(earth.z - defaultStar.z, 2));
        return distance;
    }

    public static double getDistanceBetweenInKm(CelestialObject defaultStar, CelestialObject earth) {
        double rs = getDistanceBetween(defaultStar, earth);
        return rs * KM_IN_ONE_AU;
    }

    public String toString() {
        String result = "";
        // System.out.println(planet);
        if (this != null) {
            result = String.format("%s is positioned at (%.3f, %.3f, %.3f)",
                    this.name, this.x, this.y, this.z);
        }
        return result;
    }

    @Override
    public boolean equals(Object plt) {
        CelestialObject planet = (CelestialObject) plt;
        if (this != null && planet != null && this.name == planet.name && this.x == planet.x && this.y == planet.y
                && this.z == planet.z) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (this != null) {
            return java.util.Objects.hash(this.name, this.x, this.y, this.z);
        }
        return 0;
    }
}