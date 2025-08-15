import java.util.Objects;

public class Planet extends CelestialObject {
    private Star centerStar;
    public Planet() {
        super();
        centerStar = new Star();
    }
    public Planet(String n, double x1, double y1, double z1, Star c) {
        // super(n, x, y, z);
        name = n;
        x = x1;
        y = y1;
        z = z1;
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
                Objects.equals(this.centerStar, object.centerStar);
    }

    @Override
    public int hashCode() {
        // System.out.println("test");
        return Objects.hash(x, y, z, name, centerStar);
    }

    public String toString() {
        return String.format("%s circles around %s at the %.3f AU", this.name, this.centerStar.name, getDistanceBetween(this, this.centerStar));
    }
}

    // public boolean equals(Object obj) {
    //     if(obj==null || !(obj instanceof Planet)) return false;

    //     Planet that = Planet.class.cast(obj);

    //     return this.name == that.name
    //         && this.x == that.x
    //         && this.y == that.y
    //         && this.z == that.z
    //         && this.centerStar == that.centerStar;
    // }

    // public int hashCode() {
    //     return Objects.hash(this.name, this.x, this.y, this.z, this.centerStar);
    // }