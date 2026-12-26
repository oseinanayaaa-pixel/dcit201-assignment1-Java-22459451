// Name: Nana Yaa Agyeiwaa Osei
// Student ID: 22459451
// Question 3: Polymorphism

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
        if (percent < 0) {
            throw new IllegalArgumentException("Percent cannot be negative");
        }
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        String className = e.getClass().getSimpleName();

        if (className.equals("HourlyEmployee")) {
            try {
                Object hours = e.getClass().getMethod("getHoursWorked").invoke(e);
                return e.getName() + " worked " + hours + " hours";
            } catch (ReflectiveOperationException ignored) {
            }
        } else if (className.equals("CommissionEmployee")) {
            try {
                Object sales = e.getClass().getMethod("getSalesTotal").invoke(e);
                return e.getName() + " sold GHS " + sales;
            } catch (ReflectiveOperationException ignored) {
            }
        }

        return e.getName() + " is on a fixed amount";
    }
}

