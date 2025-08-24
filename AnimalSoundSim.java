// Abstract class
abstract class Animal {
    private String name;

    public Animal(String name) {
        if(name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Animal name cannot be empty");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Abstract method
    public abstract void makeSound();
}

// Subclasses
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
    @Override
    public void makeSound() {
        System.out.println(getName() + " says Woof!");
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }
    @Override
    public void makeSound() {
        System.out.println(getName() + " says Meow!");
    }
}

class Cow extends Animal {
    public Cow(String name) {
        super(name);
    }
    @Override
    public void makeSound() {
        System.out.println(getName() + " says Moo!");
    }
}

// Main
public class AnimalSoundSim {
    public static void main(String[] args) {
        try {
            Animal[] animals = {
                    new Dog("Buddy"),
                    new Cat("Kitty"),
                    new Cow("Bessie")
            };

            for (Animal a : animals) {
                a.makeSound(); // Polymorphism
            }
        } catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

