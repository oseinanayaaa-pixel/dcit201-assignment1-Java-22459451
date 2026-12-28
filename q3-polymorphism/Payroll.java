// Name: Nana Yaa Agyeiwaa Osei | Student ID: 22459451 | Question: 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Object e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " is an hourly employee";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold GHS " + c.getSalesTotal();
        } else if (e instanceof Employee emp) {
            return emp.getName() + " is on a fixed amount";
        }
        return String.valueOf(e);
    }
}
