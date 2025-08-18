public class Sorcerer extends Character implements Healer{
    private int healCapacity;
    public Sorcerer(String nm, int maxh, int healc) {
        super(nm, maxh);
        healCapacity = healc;
    }
    public int getHealCapacity() {
        return healCapacity;
    }
    public void heal(Character c) {
        if (c.getCurrentHealth()+healCapacity <= c.getMaxHealth()) {
            c.setCurrentHealth(c.getCurrentHealth() + healCapacity);
            
        }
    }

    @Override
    public String toString() {
        if (super.getCurrentHealth() == 0) {
            return String.format("%s is a dead sorcerer. So bad, it could heal %d HP.", super.getName(), super.getCurrentHealth(), healCapacity);
        }
        return String.format("%s is a dead sorcerer. So bad, it could heal %d HP.", super.getName(), healCapacity);
        
    }
}
