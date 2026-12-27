// Name: Teye-Wayo Mavis Marteykie
// Student ID: 22443766
// Question 3: Polymorphism - Test Program

public class PayrollTest {
    public static void main(String[] args) {
        System.out.println("=== Q3: Staff Payroll Test ===");

        Employee[] staff = {
            new Employee("Kofi Annan", "STF-001", 4500.00),
            new HourlyEmployee("Abena Osei", "STF-002", 25.00, 170),
            new CommissionEmployee("Yaw Mensah", "STF-003", 2000.00, 15000.00, 0.10),
            new Intern("Efua Darko", "STF-004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default Bonus (10%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom Bonus (15%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0], 15));

        System.out.println("\nDescriptions:");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}