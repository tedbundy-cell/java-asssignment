abstract class Appliance {
    private String name;

    public Appliance(String name) {
        if(name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Appliance name cannot be empty");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void turnOn();
    public abstract void turnOff();
}

class Fan extends Appliance {
    public Fan(String name) {
        super(name);
    }
    @Override
    public void turnOn() {
        System.out.println(getName() + " is now spinning!");
    }
    @Override
    public void turnOff() {
        System.out.println(getName() + " stopped.");
    }
}

class Light extends Appliance {
    public Light(String name) {
        super(name);
    }
    @Override
    public void turnOn() {
        System.out.println(getName() + " is shining!");
    }
    @Override
    public void turnOff() {
        System.out.println(getName() + " is off.");
    }
}

class AC extends Appliance {
    public AC(String name) {
        super(name);
    }
    @Override
    public void turnOn() {
        System.out.println(getName() + " is cooling!");
    }
    @Override
    public void turnOff() {
        System.out.println(getName() + " is off.");
    }
}

public class ApplianceControlSys {
    public static void main(String[] args) {
        try {
            Appliance[] appliances = {
                    new Fan("Ceiling Fan"),
                    new Light("LED Light"),
                    new AC("Samsung AC")
            };

            for (Appliance a : appliances) {
                a.turnOn();
                a.turnOff();
            }
        } catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

