abstract class Character {
    private String name;
    private int health;

    public Character(String name, int health) throws Exception {
        if (health <= 0) throw new Exception("Invalid health value!");
        this.name = name;
        this.health = health;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }

    public abstract void attack(String weapon) throws Exception;
}

class Warrior extends Character {
    public Warrior(String name, int health) throws Exception { super(name, health); }

    @Override
    public void attack(String weapon) throws Exception {
        if (!weapon.equalsIgnoreCase("sword")) throw new Exception("Warrior can only use sword!");
        System.out.println(getName() + " attacks with a Sword!");
    }
}

class Mage extends Character {
    public Mage(String name, int health) throws Exception { super(name, health); }

    @Override
    public void attack(String weapon) throws Exception {
        if (!weapon.equalsIgnoreCase("staff")) throw new Exception("Mage can only use staff!");
        System.out.println(getName() + " casts a spell with Staff!");
    }
}

class Archer extends Character {
    public Archer(String name, int health) throws Exception { super(name, health); }

    @Override
    public void attack(String weapon) throws Exception {
        if (!weapon.equalsIgnoreCase("bow")) throw new Exception("Archer can only use bow!");
        System.out.println(getName() + " shoots an Arrow with Bow!");
    }
}

