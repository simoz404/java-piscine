import java.util.Objects;

public class Planet extends CelestialObject {
    private Star centerStar;
    public Planet() {
        centerStar = new Star();
    }
    public Planet(String n, double x, double y, double z, Star c) {
        super(n, x, y, z);
        centerStar = c;
    }
    public Star getCenterStar() {
        return centerStar;
    }

    public void setCenterStar(Star c) {
        centerStar = c;
    }

    public boolean equals(Planet c) {
        if (c != this) {
            return false;
        }
        if (!super.equals(c)) return false;
        if (!super.equals(this.centerStar)) return false;

        return this.centerStar == c.centerStar;
    }

    public int hashCode() {
        return Objects.hash(centerStar);
    }

    public String toString() {
        return String.format("%s circles around %s at the %.3f AU", this.name, this.centerStar.name, getDistanceBetween(this, this.centerStar));
    }
}

