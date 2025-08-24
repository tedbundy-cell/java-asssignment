// Base class
class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) throws IllegalArgumentException {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative!");
        }
        this.name = name;
        this.salary = salary;
    }

    public String getName() { return name; }
    public double getSalary() { return salary; }

    public double calculateBonus() {
        return 0; // Base implementation
    }
}

// Subclass for permanent employee
class PermanentEmployee extends Employee {
    public PermanentEmployee(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.20; // 20% bonus
    }
}

// Subclass for contract employee
class ContractEmployee extends Employee {
    public ContractEmployee(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.10; // 10% bonus
    }
}

// Demo
public class EmployeeBonusSys {
    public static void main(String[] args) {
        try {
            Employee e1 = new PermanentEmployee("Alice", 50000);
            Employee e2 = new ContractEmployee("Bob", 30000);

            System.out.println(e1.getName() + " Bonus: " + e1.calculateBonus());
            System.out.println(e2.getName() + " Bonus: " + e2.calculateBonus());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


