package lab06;

import java.util.ArrayList;
import java.util.List;

abstract class GameCharacter {
    private String name;
    private int health;

    public GameCharacter(String name, int health) {
        this.name = name;
        this.health = Math.max(0, health);
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public abstract void attack();
}

class Warrior extends GameCharacter {
    public Warrior(String name, int health) {
        super(name, health);
    }

    @Override
    public void attack() {
        System.out.println("Warrior " + getName() + " swings a sword");
    }
}

class Mage extends GameCharacter {
    public Mage(String name, int health) {
        super(name, health);
    }

    @Override
    public void attack() {
        System.out.println("Mage " + getName() + " casts a firebolt");
    }
}

class Archer extends GameCharacter {
    public Archer(String name, int health) {
        super(name, health);
    }

    @Override
    public void attack() {
        System.out.println("Archer " + getName() + " looses an arrow");
    }
}

public class Exercise03Demo {
    public static void main(String[] args) {
        List<GameCharacter> characters = new ArrayList<>();
        characters.add(new Warrior("Ada", 100));
        characters.add(new Mage("Lin", 80));
        characters.add(new Archer("Sam", 90));

        for (GameCharacter character : characters) {
            character.attack();
        }
    }
}