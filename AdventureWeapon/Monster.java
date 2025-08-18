public class Monster extends Character {
    public Monster(String nm, int maxh, Weapon w) {
        super(nm, maxh, w);
    }

    @Override
    public void attack(Character c) {
        if (c.getWeapon().getName().isEmpty()) {
            c.takeDamage(c.getWeapon().getDamge());
        } else {
            c.takeDamage(7);
        }
    }

    @Override
    public void takeDamage(int damage) {
        if (getCurrentHealth() - damage >= 0) {
            super.setCurrentHealth(super.getCurrentHealth() - (int) Math.floor(damage * 0.8));
        } else {
            super.setCurrentHealth(0);
        }
    }

    @Override
    public String toString() {
        if (super.getCurrentHealth() != 0) {
            return String.format("%s is a monster with %d HP. He has the weapon %s", getName(), super.getCurrentHealth(), super.getWeapon().toString());
        }
        return String.format("%s is a monster and is dead. He has the weapon %s", getName(), super.getWeapon().toString());
    }
}
