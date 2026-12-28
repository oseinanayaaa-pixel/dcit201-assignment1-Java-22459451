// Name: Nana Yaa Agyeiwaa Osei | Student ID: 22459451 | Question: 3
public class HourlyEmployee extends Employee {
    private String name;
    private String staffId;
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, hourlyRate * hoursWorked);
        this.name = name;
        this.staffId = staffId;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }

    public String getRole() {
        return "Hourly";
    }

    @Override
    public String toString() {
        return staffId + " | " + name + " | " + getRole() + " | GHS " + String.format("%.2f", calculatePay());
    }
}

