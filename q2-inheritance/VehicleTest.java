/*
 * Name:Anass Abdallah
 * Student ID:22486389
 * Question: 2 
 */
public class VehicleTest {
    public static void main(String[] args) {
        
        Vehicle[] vehicles = new Vehicle[4];
        vehicles[0] = new Trotro("GT-1234-23", 15, 5.0, "Madina - Legon");
        vehicles[1] = new Taxi("GT-2418-20", 3.0, true);
        vehicles[2] = new IntercityBus("GT-5678-23", 20, 10.0, "Madina - Nkawkaw");
        vehicles[3] = new VipBus("GT-9012-26", 30, 10.0, "Kumasi - Accra", true);

        System.out.println(" VEHICLE FARE MANAGEMENT SYSTEM "); 
        System.out.println("Fare calculations for a distance of 20 km");    

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());

        double fare = vehicle.calculateFare(20);

        System.out.printf("Fare: GHS %.2f%n", fare);
    }
}
    }

