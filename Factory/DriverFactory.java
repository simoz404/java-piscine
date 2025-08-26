public class DriverFactory {
    public static  Driver getDriver(String s) {
        switch (s) {
            case "Car":
                return new CarDriver();
            case "Plane":
                return new PlaneDriver();
        }
        return null;
    }
}
