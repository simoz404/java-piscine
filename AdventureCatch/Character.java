import java.util.ArrayList;
import java.util.List;

public abstract class Character {
    private  final int maxHealth;
    private  int currentHealth;
    private  final String name;
    private static final  String f = "------------------------------------------";

    private final  Weapon weapon;
    private static  List<Character> allCharacters = new ArrayList<>();

    public Character(String name1, int maxh, Weapon w) {
        name = name1;
        maxHealth = maxh;
        currentHealth = maxh;
        allCharacters.add(this);
        weapon = w;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getCurrentHealth() {
        return currentHealth;
    }

    protected void setCurrentHealth(int currentH) {
        currentHealth = currentH;
    }

    public String getName() {
        return name;
    }

    public Weapon getWeapon() {
        return weapon;
    }
    @Override
    public String toString() {
        if (currentHealth == 0) {
            return String.format("%s : KO", name);
        }
        return  String.format("%s : %d/%d", name, currentHealth, maxHealth);
    }

    public abstract void takeDamage(int damage) throws DeadCharacterException;

    // public void  takeDamage(int damage) {
    //     if (currentHealth-damage >= 0) {
    //         currentHealth -= damage;
    //     } else {
    //         currentHealth = 0;
    //     }
    // }
    
    public abstract void attack(Character c) throws DeadCharacterException;

    // public void attack(Character c) {
    //     c.takeDamage(9);
    // }
    
public static String printStatus() {
    String res = f + "\n";
    if (!allCharacters.isEmpty()) {
        res += "Characters currently fighting :\n";
        for (Character elem : allCharacters) {
            res += String.format(" - %s\n", elem.toString());
        }
    } else {
        res += "Nobody's fighting right now !\n";
    }
    res += f + "\n";
    return res;
}

    public static Character fight(Character c1, Character c2) {
        while (c1.currentHealth != 0 && c2.currentHealth != 0) {
        try {
            c1.attack(c2);
        } catch (DeadCharacterException e) {
            break;
        }
        try {
            c2.attack(c1);
        } catch (DeadCharacterException e) {
            break;
        }
        }
        if (c2.currentHealth == 0) {
            return c1;
        }
        return c2;
    } 
}
