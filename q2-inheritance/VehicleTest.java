// Name: Apoga Nelly | Student ID: 22437404 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina to Circle"),
            new Taxi("GW-2345-25", 20.00, true),
            new IntercityBus("GT-3456-26", 45, 30.00, "STC"),
            new VipBus("GV-4567-27", 30, 50.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", vehicle.calculateFare(20));
            System.out.println();
        }
    }
}
