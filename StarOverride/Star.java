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


    public boolean equals(Star c) {
        if (c == null) {
            return false;
        }

        if ( getClass() != c.getClass()) return false;

        CelestialObject co = new CelestialObject(c.name,c.x,c.y,c.z);
        
        if (super.equals(co) && c.magnitude == magnitude) {
            return true;
        }

        return  false;
    }

    public int hashCode() {
        return Objects.hash(name, x, y, z, magnitude);
    }

    public String toString() {
        return String.format("%s shines at the %.3f magnitude", name, magnitude);
    }
}
