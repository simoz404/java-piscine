public class Templar extends Character implements Healer, Tank {
    private final int healCapacity;
    private final int shield;
    public Templar(String nm, int maxh, int healc, int sh, Weapon w) {
        super(nm, maxh, w);
        healCapacity = healc;
        shield = sh;
    }

    @Override
    public int getHealCapacity() {
        return healCapacity;
    }

    @Override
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
    public int getShield() {
        return shield;
    }

    @Override
    public void attack(Character c) throws DeadCharacterException {
        if (c.getCurrentHealth() == 0) {
            throw new DeadCharacterException(c);
        }
        heal(this);
        if (getWeapon() != null) {
            c.takeDamage(getWeapon().getDamage());
        } else {
            c.takeDamage(6);
        }
    }

    @Override
    public void takeDamage(int damage) throws DeadCharacterException {
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }
        int actualDamage = damage - shield;
        if (actualDamage < 0) {
            actualDamage = 0;  
        }
        
        if (super.getCurrentHealth() - actualDamage >= 0) {
            super.setCurrentHealth(super.getCurrentHealth() - actualDamage);
        } else {
            super.setCurrentHealth(0);
        }
    }

    public String toString() {
        if (super.getCurrentHealth() == 0) {
        return String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP. He has the weapon %s", super.getName(),shield, healCapacity, super.getWeapon().toString());
        }
        return String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d. He has the weapon %s", super.getName(), super.getCurrentHealth(), healCapacity, shield, super.getWeapon().toString());
        
    }
}
