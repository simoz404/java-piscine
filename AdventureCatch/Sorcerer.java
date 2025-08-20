public class Sorcerer extends Character implements Healer{
    private final int healCapacity;
    public Sorcerer(String nm, int maxh, int healc, Weapon w) {
        super(nm, maxh, w);
        healCapacity = healc;
    }
    public int getHealCapacity() {
        return healCapacity;
    }

    public void heal(Character c) throws DeadCharacterException {
        if (c.getCurrentHealth() == 0) {
            throw new DeadCharacterException(c);
        }
        if (c.getCurrentHealth()+healCapacity <= c.getMaxHealth()) {
            int last = c.getCurrentHealth() + healCapacity;
            c.setCurrentHealth(last);
        } else {
        c.setCurrentHealth(c.getMaxHealth());
        }
    }

    @Override
    public void attack(Character c) throws DeadCharacterException {
        if (c.getCurrentHealth() == 0) {
            throw new DeadCharacterException(c);
        }
        try {
            
        } catch (Exception e) {
            // TODO: handle exception
        }
        heal(this);
        if (getWeapon() != null) {
            c.takeDamage(getWeapon().getDamage());
        } else {
            c.takeDamage(10);
        }
    }

    @Override
    public void takeDamage(int damage) throws DeadCharacterException {
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }
        if (super.getCurrentHealth()-damage >= 0) {
            setCurrentHealth(getCurrentHealth()-damage);
        } else {
            setCurrentHealth(0);
        }
    }

    @Override
    public String toString() {
        if (super.getCurrentHealth() == 0) {
        return String.format("%s is a dead sorcerer. So bad, it could heal %d HP. He has the weapon %s", super.getName(), healCapacity, super.getWeapon().toString());
        }
        return String.format("%s is a sorcerer with %d HP. It can heal %d HP. He has the weapon %s", super.getName(), super.getCurrentHealth(), healCapacity, super.getWeapon().toString());
        
    }
}
