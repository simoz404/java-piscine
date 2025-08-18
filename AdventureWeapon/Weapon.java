public class Weapon {
    private String name;
    private int damage;

    public Weapon(String nm, int dm) {
        name = nm;
        damage = dm;
    }
    
    public String getName() {
        return name;
    }

    public int getDamge() {
        return damage;
    }

    @Override
    public String toString() {
        return String.format("%s deals %d damages", name, damage);
    }

    
}
