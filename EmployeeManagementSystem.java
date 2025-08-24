// Custom Exception
class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String message) {
        super(message);
    }
}

// Abstract Class
abstract class Employee {
    private String name;
    private double baseSalary;

    public Employee(String name, double baseSalary) throws InvalidSalaryException {
        if (baseSalary < 0) {
            throw new InvalidSalaryException("Salary cannot be negative!");
        }
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() { return name; }
    public double getBaseSalary() { return baseSalary; }

    // Abstract method for polymorphism
    public abstract double calculateSalary();
}

// Subclass: Manager
class Manager extends Employee {
    private double bonus;

    public Manager(String name, double baseSalary, double bonus) throws InvalidSalaryException {
        super(name, baseSalary);
        if (bonus < 0) throw new InvalidSalaryException("Bonus cannot be negative!");
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }
}

// Subclass: Developer
class Developer extends Employee {
    private double overtimePay;

    public Developer(String name, double baseSalary, double overtimePay) throws InvalidSalaryException {
        super(name, baseSalary);
        if (overtimePay < 0) throw new InvalidSalaryException("Overtime pay cannot be negative!");
        this.overtimePay = overtimePay;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + overtimePay;
    }
}

// Test Class
public class Main {
    public static void main(String[] args) {
        try {
            Employee e1 = new Manager("Alice", 50000, 10000);
            Employee e2 = new Developer("Bob", 40000, 5000);

            System.out.println(e1.getName() + " Salary: " + e1.calculateSalary());
            System.out.println(e2.getName() + " Salary: " + e2.calculateSalary());
        } catch (InvalidSalaryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

