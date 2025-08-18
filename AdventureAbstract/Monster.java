public class Monster extends Character {
    public Monster(String nm, int maxh) {
        super(nm, maxh);
    }

    @Override
    public void attack(Character c) {
        c.takeDamage(7);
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
            return String.format("%s is a monster with %d HP", getName(), super.getCurrentHealth());
        }
        return String.format("%s is a monster and is dead", getName());
    }
}
