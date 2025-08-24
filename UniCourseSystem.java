abstract class Course {
    private String courseCode;
    private int credits;

    public Course(String courseCode, int credits) {
        if(credits <= 0) {
            throw new IllegalArgumentException("Credits must be positive");
        }
        this.courseCode = courseCode;
        this.credits = credits;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public int getCredits() {
        return credits;
    }

    public abstract int calculateWorkload();
}

class TheoryCourse extends Course {
    public TheoryCourse(String courseCode, int credits) {
        super(courseCode, credits);
    }

    @Override
    public int calculateWorkload() {
        return getCredits() * 10; // Example: 10 hours per credit
    }
}

class LabCourse extends Course {
    public LabCourse(String courseCode, int credits) {
        super(courseCode, credits);
    }

    @Override
    public int calculateWorkload() {
        return getCredits() * 15; // Example: 15 hours per credit
    }
}

public class UniCourseSystem {
    public static void main(String[] args) {
        try {
            Course[] courses = {
                    new TheoryCourse("CS101", 3),
                    new LabCourse("CS102L", 2)
            };

            for (Course c : courses) {
                System.out.println(c.getCourseCode() + " Workload: " + c.calculateWorkload() + " hours");
            }
        } catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

