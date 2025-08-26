public class TransportFactory {
    public int getTransport(String s) {
        switch (s) {
            case "Car":
                Car c = new Car();
                return c.getDistance();
            case "Plane":
                Plane p = new Plane();
                return p.getDistance();
            default: return 0;
        }
    }
}
