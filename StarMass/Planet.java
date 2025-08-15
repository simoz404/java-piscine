public class Planet extends CelestialObject {
    private Star centerStar;

    public Planet() {
        super();
        centerStar = new Star();
    }

    public Planet(String name1, double x1, double y1, double z1, Star centerStar1, int m1) {
        x = x1;
        y = y1;
        z = z1;
        setMass(m1);
        centerStar = centerStar1;
        name = name1;
    }

    public Star getCenterStar() {
        return centerStar;
    }

    public void setCenterStar(Star centerStar1) {
        centerStar = centerStar1;
    }

    @Override
    public String toString() {
        String result = "";
        // System.out.println(planet);
        if (this != null) {
            result = String.format("%s circles around %s at the %.3f AU",
                    this.name, centerStar.name, getDistanceBetween(this, centerStar));
        }
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Planet planet = (Planet) obj;
        // System.out.println(planet.magnitude);
        // System.out.println(magnitude);
        return Double.compare(planet.x, this.x) == 0 &&
                Double.compare(planet.y, this.y) == 0 &&
                Double.compare(planet.z, this.z) == 0 &&
                java.util.Objects.equals(planet.centerStar, this.centerStar) &&
                java.util.Objects.equals(name, planet.name);
    }

    public int hashCode() {
        if (this != null) {
            return java.util.Objects.hash(this.name, this.x, this.y, this.z, this.centerStar);
        }
        return 0;
    }
}