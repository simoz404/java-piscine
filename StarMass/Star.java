public class Star extends CelestialObject {
    private double magnitude;

    public Star() {
        x = 0.0;
        y = 0.0;
        z = 0.0;
        setMass(0);
        magnitude = 0.0;
        name = "Soleil";
    }

    public Star(String name1, double x1, double y1, double z1, double magnitude1, int m1) {
        x = x1;
        y = y1;
        z = z1;
        setMass(m1);
        magnitude = magnitude1;
        name = name1;
    }

    public double getMagnitude() {
        return magnitude;
    }

    public void setMagnitude(double magnitude1) {
        magnitude = magnitude1;
    }

    public String toString() {
        String result = "";
        // System.out.println(planet);
        if (this != null) {
            result = String.format("%s shines at the %.3f magnitude",
                    this.name, this.magnitude);
        }
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Star planet = (Star) obj;
        // System.out.println(planet.magnitude);
        // System.out.println(magnitude);
        return Double.compare(planet.x, this.x) == 0 &&
               Double.compare(planet.y, this.y) == 0 &&
               Double.compare(planet.z, this.z) == 0 &&
               planet.magnitude == this.magnitude &&
               java.util.Objects.equals(name, planet.name);
    }

    public int hashCode() {
        if (this != null) {
            return java.util.Objects.hash(this.name, this.x, this.y, this.z, this.magnitude);
        }
        return 0;
    }
}