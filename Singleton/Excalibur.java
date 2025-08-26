public class Excalibur{
    private final String name;
    private Excalibur instance; 

    private Excalibur(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public  Excalibur getInstance(String name) {
        if (instance == null) {
            instance = new Excalibur(name);
        }
        return instance;
    }
}
