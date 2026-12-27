// Name: Teye-Wayo Mavis Marteykie
// Student ID: 22443766
// Question 3: Polymorphism (Staff Payroll)

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.00);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}