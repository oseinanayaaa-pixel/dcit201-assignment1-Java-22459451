// Name: Nana Yaa Agyeiwaa Osei | Student ID: 22459451 | Question: 3
class Employee {
    private String name;
    private String staffId;
    private double baseSalary;

    public Employee(String name, String staffId, double baseSalary) {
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
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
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

    public String getRole() {
        return "Commission";
    }
}
