import java.util.Objects;

public class Planet extends CelestialObject {
    private Star centerStar;
    
    public Planet() {
        super();
        centerStar = new Star();
    }
    
    public Planet(int mass) {
        super(mass);
        centerStar = new Star();
    }
    
    public Planet(String n, double x1, double y1, double z1, Star c, int mass) {
        super(n, x1, y1, z1, mass);
        centerStar = c;
    }
    
    public Star getCenterStar() {
        return centerStar;
    }

    public void setCenterStar(Star c) {
        centerStar = c;
    }

    public boolean equals(Planet object) {
        if (object == null || !(object instanceof Planet))
            return false;

        return this.getX() == object.getX() &&
                this.getY() == object.getY() &&
                this.getZ() == object.getZ() &&
                this.getName().equals(object.getName()) &&
                this.getMass() == object.getMass() &&
                Objects.equals(this.centerStar, object.centerStar);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y, z, name, super.getMass(), centerStar);
    }

    public String toString() {
        return String.format("%s circles around %s at the %.3f AU", this.name, this.centerStar.name, getDistanceBetween(this, this.centerStar));
    }
}