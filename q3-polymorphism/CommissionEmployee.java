// Name: Nana Yaa Agyeiwaa Osei | Student ID: 22459451 | Question: 3
public class CommissionEmployee extends Employee {
    private double baseSalary;
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.baseSalary = baseSalary;
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    public double calculatePay() {
        return baseSalary + salesTotal * commissionRate;
    }

    public String getRole() {
        return "Commission";
    }
}
