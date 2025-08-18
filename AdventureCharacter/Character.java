public class Character {
    private  final int maxHealth;
    private  int currentHealth;
    private  final String name;

    public Character(String name1, int maxh) {
        name = name1;
        maxHealth = maxh;
        currentHealth = maxh;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getCurrentHealth() {
        return currentHealth;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        if (currentHealth == 0) {
            return String.format("%s : KO", name);
        }
        return  String.format("%s : %d/%d", name, currentHealth, maxHealth);
    }

    public void  takeDamage(int damage) {
        if (currentHealth-damage >= 0) {
            currentHealth -= damage;
        } else {
            currentHealth = 0;
        }
    }
    
    public void attack(Character c) {
        c.takeDamage(9);
    }
}
