// Name:Teye-Wayo Mavis Marteykie
// Student ID: 22443766
// Question 2: Inheritance - Test Program

public class VehicleTest {
    public static void main(String[] args) {
        System.out.println("=== Q2: Transport Fares Test (20 km trip) ===");

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
            new Taxi("GW-5678-24", 10.00, true),
            new IntercityBus("AS-9012-23", 45, 25.00, "STC"),
            new VipBus("GE-3456-25", 32, 35.00, "VIP Jeoun", true)
        };

        double distance = 20.0;
        for (Vehicle v : vehicles) {
            System.out.printf("%s | 20km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(distance));
        }
    }
}