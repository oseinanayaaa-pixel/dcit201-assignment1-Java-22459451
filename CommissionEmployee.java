// Name: Nana Yaa Agyeiwaa Osei
// Student ID: 22459451
// Question 3: Polymorphism

class Employee {
    private final String name;
    private final String staffId;
    private final double baseSalary;

    public Employee(String name, String staffId, double baseSalary) {
        if (baseSalary < 0) {
            throw new IllegalArgumentException("Base salary cannot be negative");
        }
        this.name = name;
        this.staffId = staffId;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public double calculatePay() {
        return baseSalary;
    }

    public String getRole() {
        return "Employee";
    }
}

public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate; // 0.05 means 5%

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        if (salesTotal < 0 || commissionRate < 0) {
            throw new IllegalArgumentException("Sales and rate cannot be negative");
        }
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}

