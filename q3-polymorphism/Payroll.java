// Name: Teye-Wayo Mavis Marteykie
// Student ID: 22443766
// Question 3: Polymorphism (Staff Payroll)

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return String.format("%s sold GHS %.2f.", e.getName(), c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}