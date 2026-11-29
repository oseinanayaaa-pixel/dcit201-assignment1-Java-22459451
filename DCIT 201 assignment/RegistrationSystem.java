import java.util.ArrayList;

public class RegistrationSystem {

    private ArrayList<Course> courses;

    public RegistrationSystem() {
        courses = new ArrayList<>();
    }

    public void addCourse(Course course) {

        if (findCourse(course.getCourseCode()) != null) {
            System.out.println("Course code already exists.");
            return;
        }

        courses.add(course);
        System.out.println("Course added: " + course.getCourseCode());
    }

    public Course findCourse(String courseCode) {

        for (Course course : courses) {
            if (course.getCourseCode().equalsIgnoreCase(courseCode)) {
                return course;
            }
        }

        return null;
    }

    public void registerStudent(String courseCode) {

        Course course = findCourse(courseCode);

        if (course != null) {
            course.registerStudent();
        } else {
            System.out.println("Course not found.");
        }
    }

    public void removeRegistration(String courseCode) {

        Course course = findCourse(courseCode);

        if (course != null) {
            course.removeStudent();
        } else {
            System.out.println("Course not found.");
        }
    }

    public void displayCourses() {

        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        for (Course course : courses) {
            System.out.println(course);
        }
    }
}