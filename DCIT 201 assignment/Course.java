public class Course {
    private String courseCode;
    private String courseTitle;
    private int creditHours;
    private int capacity;
    private int registeredStudents;

    public Course(String courseCode, String courseTitle,
                  int creditHours, int capacity) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;

        if (creditHours > 0) {
            this.creditHours = creditHours;
        } else {
            throw new IllegalArgumentException(
                    "Credit hours must be greater than zero.");
        }

        if (capacity > 0) {
            this.capacity = capacity;
        } else {
            throw new IllegalArgumentException(
                    "Capacity must be greater than zero.");
        }

        this.registeredStudents = 0;
    }

    // Getters
    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getRegisteredStudents() {
        return registeredStudents;
    }

    // Setters
    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public void setCreditHours(int creditHours) {
        if (creditHours > 0) {
            this.creditHours = creditHours;
        } else {
            System.out.println("Credit hours must be greater than zero.");
        }
    }

    public void setCapacity(int capacity) {
        if (capacity > 0 && capacity >= registeredStudents) {
            this.capacity = capacity;
        } else {
            System.out.println(
                    "Invalid capacity. It cannot be less than registered students.");
        }
    }

    // Registration methods
    public void registerStudent() {
        if (registeredStudents < capacity) {
            registeredStudents++;
            System.out.println("Student registered successfully in " + courseCode);
        } else {
            System.out.println("Course " + courseCode + " is full.");
        }
    }

    public void removeStudent() {
        if (registeredStudents > 0) {
            registeredStudents--;
            System.out.println("Registratremoved from " + courseCode);
        } else {
            System.out.println("No students registered in " + courseCode);
        }
    }

    public int getAvailableSlots() {
        return capacity - registeredStudents;
    }

    @Override
    public String toString() {
        return "Course Code: " + courseCode +
                "\nTitle: " + courseTitle +
                "\nCredit Hours: " + creditHours +
                "\nCapacity: " + capacity +
                "\nRegistered Students: " + registeredStudents +
                "\nAvailable Slots: " + getAvailableSlots();
    }
}