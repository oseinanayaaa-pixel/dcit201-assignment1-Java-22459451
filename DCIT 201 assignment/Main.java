public class Main {

    public static void main(String[] args) {

        RegistrationSystem system = new RegistrationSystem();

        // Add courses
        Course c1 = new Course("CS101",
                "Introduction to Programming", 3, 3);

        Course c2 = new Course("CS201",
                "Data Structures", 4, 2);

        Course c3 = new Course("CS301",
                "Database Systems", 3, 5);

        system.addCourse(c1);
        system.addCourse(c2);
        system.addCourse(c3);

        System.out.println("\n=== AVAILABLE COURSES ===");
        system.displayCourses();

        // Register students
        System.out.println("\n=== REGISTER STUDENTS ===");
        system.registerStudent("CS101");
        system.registerStudent("CS101");
        system.registerStudent("CS201");

        // Fill course to capacity
        System.out.println("\n=== FILLING CS101 ===");
        system.registerStudent("CS101");

        // Attempt registration beyond capacity
        System.out.println("\n=== ATTEMPT EXTRA REGISTRATION ===");
        system.registerStudent("CS101");

        // Remove registration
        System.out.println("\n=== REMOVE REGISTRATION ===");
        system.removeRegistration("CS101");

        Course course = system.findCourse("CS101");

        if (course != null) {
            System.out.println("\nUpdated Course Information:");
            System.out.println(course);
        }

        // Invalid capacity update
        System.out.println("\n=== INVALID CAPACITY TEST ===");
        course.setCapacity(1);

        // Final display
        System.out.println("\n=== FINAL COURSE LIST ===");
        system.displayCourses();
    }
}