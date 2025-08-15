import java.util.Objects;

public class Star extends CelestialObject {
    private double magnitude;

    public Star() {

    }
    public Star(String n, double x1, double y1, double z1, double m) {
        super(n,x1,y1,z1);
        magnitude = m;
    }
    public double  getMagnitude() {
        return magnitude;
    }
    public void setMagnitude(double m) {
        magnitude = m;
    }


    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        Star c = (Star) obj;
        if (c == null) {
            return false;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        // if (!super.equals(c.centerStar)) return false;

        return Objects.equals(this.magnitude, c.magnitude) &&
                this.x == c.x &&
                this.y == c.y &&
                this.z == c.z &&
                this.name.equals(c.name);
    }

    public int hashCode() {
        return Objects.hash(name, x, y, z, magnitude);
    }

    public String toString() {
        return String.format("%s shines at the %.3f magnitude", name, magnitude);
    }
}
