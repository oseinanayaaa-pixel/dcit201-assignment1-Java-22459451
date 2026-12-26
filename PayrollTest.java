// Name: YOUR NAME
// Student ID: YOUR ID
// Question 3: Polymorphism

public class PayrollTest {
    public static class Employee {
        private final String name;
        private final String id;
        private final double salary;

        public Employee(String name, String id, double salary) {
            this.name = name;
            this.id = id;
            this.salary = salary;
        }

        public String getName() { return name; }
        public String getId() { return id; }
        public double calculateSalary() { return salary; }

        @Override
        public String toString() {
            return name + " (" + id + "): GHS " + calculateSalary();
        }
    }

    public static class HourlyEmployee extends Employee {
        public HourlyEmployee(String name, String id, double hourlyRate, double hours) {
            super(name, id, validate(hourlyRate, hours));
            if (hourlyRate < 0 || hours < 0) {
                throw new IllegalArgumentException("Hourly rate and hours must be non-negative");
            }
        }

        private static double validate(double hourlyRate, double hours) {
            if (hourlyRate < 0 || hours < 0) {
                throw new IllegalArgumentException("Hourly rate and hours must be non-negative");
            }
            return hourlyRate * hours;
        }
    }

    public static class CommissionEmployee extends Employee {
        public CommissionEmployee(String name, String id, double baseSalary,
                                 double sales, double commissionRate) {
            super(name, id, baseSalary + (sales * commissionRate));
        }
    }

    public static class Intern extends Employee {
        public Intern(String name, String id) {
            super(name, id, 500);
        }
    }

    public static class Payroll {
        public static double totalPayroll(Employee[] staff) {
            double total = 0;
            for (Employee employee : staff) {
                total += employee.calculateSalary();
            }
            return total;
        }

        public static double calculateBonus(Employee employee) {
            return employee.calculateSalary() * 0.10;
        }

        public static double calculateBonus(Employee employee, double percentage) {
            if (percentage < 0) {
                throw new IllegalArgumentException("Bonus percentage cannot be negative");
            }
            return employee.calculateSalary() * percentage / 100;
        }

        public static String describe(Employee employee) {
            return employee.getClass().getSimpleName() + ": " + employee;
        }
    }

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama", "E001", 3000),
            new HourlyEmployee("Kofi", "E002", 20, 170),
            new CommissionEmployee("Esi", "E003", 1500, 10000, 0.05),
            new Intern("Yaw", "E004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("Total payroll: GHS " + Payroll.totalPayroll(staff));
        System.out.println("Bonus (10%): GHS " + Payroll.calculateBonus(staff[0]));
        System.out.println("Bonus (15%): GHS " + Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        // Failing cases
        try {
            new HourlyEmployee("Abena", "E005", 20, -5);
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
        try {
            Payroll.calculateBonus(staff[0], -10);
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}

