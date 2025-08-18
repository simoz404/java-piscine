public class Sorcerer extends Character implements Healer{
    private final int healCapacity;
    public Sorcerer(String nm, int maxh, int healc) {
        super(nm, maxh);
        healCapacity = healc;
    }
    public int getHealCapacity() {
        return healCapacity;
    }
    public void heal(Character c) {
        if (c.getCurrentHealth()+healCapacity <= c.getMaxHealth()) {
            int last = c.getCurrentHealth() + healCapacity;
            c.setCurrentHealth(last);
        } else {
        c.setCurrentHealth(c.getMaxHealth());
        }
    }

    @Override
    public void attack(Character c) {
        heal(c);
        c.takeDamage(10);
    }

    @Override
    public void  takeDamage(int damage) {
        if (super.getCurrentHealth()-damage >= 0) {
            super.setCurrentHealth(super.getCurrentHealth()-damage);
        } else {
            super.setCurrentHealth(0);
        }
    }

    @Override
    public String toString() {
        if (super.getCurrentHealth() == 0) {
        return String.format("%s is a dead sorcerer. So bad, it could heal %d HP.", super.getName(), healCapacity);
        }
        return String.format("%s is a sorcerer with %d HP. It can heal %d HP.", super.getName(), super.getCurrentHealth(), healCapacity);
        
    }
}
