import java.util.Objects;

public class CelestialObject {
    public double x;
    public double y;
    public double z;
    public String name;
    private int mass;
    public static double KM_IN_ONE_AU = 150000000;

    public CelestialObject() {
        name = "Soleil";
        mass = 0;
    }
    
    public CelestialObject(int mass) {
        name = "Soleil";
        this.mass = mass;
    }
    
    public CelestialObject(String name1, double x1, double y1, double z1, int mass) {
        x = x1;
        y = y1;
        z = z1;
        name = name1;
        this.mass = mass;
    }
    
    public double getX() {
        return x;
    }
    
    public void setX(double x1) {
        x = x1;
    }
    
    public double getY() {
        return y;
    }
    
    public void setY(double y1) {
        y = y1;
    }
    
    public double getZ() {
        return z;
    }
    
    public void setZ(double z1) {
        z = z1;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name1) {
        name = name1;
    }
    
    public int getMass() {
        return mass;
    }
    
    public void setMass(int mass) {
        this.mass = mass;
    }

    public static double getDistanceBetween(CelestialObject c1, CelestialObject c2) {
        return Math.sqrt(Math.pow((c1.x - c2.x), 2) + Math.pow((c1.y - c2.y), 2) + Math.pow((c1.z - c2.z), 2));
    }

    public static double getDistanceBetweenInKm(CelestialObject c1, CelestialObject c2) {
        return getDistanceBetween(c1, c2) * KM_IN_ONE_AU;
    }

    public String toString() {
        return String.format("%s is positioned at (%.3f, %.3f, %.3f)", name, x, y, z);
    }
    
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        if (this.getClass() != o.getClass()) return false;
        CelestialObject other = (CelestialObject) o;
        return Double.compare(this.x, other.x) == 0 &&
               Double.compare(this.y, other.y) == 0 &&
               Double.compare(this.z, other.z) == 0 &&
               Objects.equals(this.name, other.name) &&
               this.mass == other.mass;
    }

    public int hashCode() {
        return Objects.hash(x, y, z, name, mass);
    }
}