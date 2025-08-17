import java.util.ArrayList;

class Student {
    private String name;
    private int id;
    private ArrayList<String> registeredCourses;

    // Constructor
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
        this.registeredCourses = new ArrayList<>();
    }

    // Method to register a course
    public void registerCourse(String course) {
        registeredCourses.add(course);
        System.out.println(course + " has been registered.");
    }

    // Method to view all registered courses
    public void viewRegisteredCourses() {
        System.out.println("\nCourses registered by " + name + " (ID: " + id + "):");
        if (registeredCourses.isEmpty()) {
            System.out.println("No courses registered.");
        } else {
            for (String course : registeredCourses) {
                System.out.println("- " + course);
            }
        }
    }
}

// Main class to test
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Arun", 101);

        // Register some courses
        s1.registerCourse("Mathematics");
        s1.registerCourse("Physics");
        s1.registerCourse("Computer Science");

        // View all registered courses
        s1.viewRegisteredCourses();
    }
}
