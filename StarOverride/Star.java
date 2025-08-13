import java.util.Objects;

public class Star extends CelestialObject {
    private double magnitude;

    public Star() {

    }
    public Star(String n, double x1, double y1, double z1, double m) {
        name = n;
        x = x1;
        y = y1;
        z = z1;
        magnitude = m;
    }
    public double  getMagnitude() {
        return magnitude;
    }
    public void setMagnitude(double m) {
        magnitude = m;
    }

    public boolean equals(Star c) {
        if (c == null || c.name.length() != name.length() || !c.name.contains(name) || c.x != x || c.y != y | c.z != z || c.magnitude != magnitude) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Objects.hash(name, x, y, z, magnitude);
    }

    public String toString() {
        return String.format("%s shines at the %.3f magnitude", name, magnitude);
    }
}
