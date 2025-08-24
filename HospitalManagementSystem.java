class InvalidPersonDataException extends Exception {
    public InvalidPersonDataException(String message) {
        super(message);
    }
}

abstract class Person {
    private String name;

    public Person(String name) throws InvalidPersonDataException {
        if (name == null || name.isEmpty()) throw new InvalidPersonDataException("Name cannot be empty!");
        this.name = name;
    }

    public String getName() { return name; }
}

class Doctor extends Person {
    private String specialization;

    public Doctor(String name, String specialization) throws InvalidPersonDataException {
        super(name);
        if (specialization == null || specialization.isEmpty())
            throw new InvalidPersonDataException("Specialization cannot be empty!");
        this.specialization = specialization;
    }

    public String getSpecialization() { return specialization; }
}

class Patient extends Person {
    private int age;

    public Patient(String name, int age) throws InvalidPersonDataException {
        super(name);
        if (age <= 0) throw new InvalidPersonDataException("Age must be positive!");
        this.age = age;
    }

    public int getAge() { return age; }
}

public class HospitalManagementSystem {
    public static void main(String[] args) {
        try {
            Doctor d = new Doctor("Dr. Smith", "Cardiology");
            Patient p = new Patient("John Doe", 30);

            System.out.println(d.getName() + " - " + d.getSpecialization());
            System.out.println(p.getName() + " - Age: " + p.getAge());
        } catch (InvalidPersonDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
