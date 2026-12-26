public class VehicleTest {
    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.0),

            new Trotro("GT-2345-24", 15, 3.0, "Madina"),

            new Taxi("GX-3456-24", 10.0, true),

            new IntercityBus("AS-4567-24", 50, 20.0, "STC"),

            new VipBus("GR-5678-24", 45, 30.0, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20 km: GH₵" + v.calculateFare(20));
            System.out.println();
        }
    }
}
    

