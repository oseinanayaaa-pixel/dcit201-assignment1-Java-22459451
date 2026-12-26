public class VehicleTest {
    public static void main(String[] args) {

        Object[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.0),

            new Trotro("GT-2345-24", 15, 3.0, "Madina"),

            new Tag("GX-3456-24", 10.0, true),

            createVehicle("IntercityBus",
                new Class<?>[] { String.class, int.class, double.class, String.class },
                "AS-4567-24", 50, 20.0, "STC"),

            new VipBus("GR-5678-24", 45, 30.0, "VIP", true)
        };

        for (Object v : vehicles) {
            if (v instanceof Vehicle) {
                Vehicle vehicle = (Vehicle) v;
                System.out.println(vehicle.getDetails());
                System.out.println("Fare for 20 km: GH₵" + vehicle.calculateFare(20));
            } else {
                try {
                    Object details = v.getClass().getMethod("getDetails").invoke(v);
                    Object fare = v.getClass().getMethod("calculateFare", double.class).invoke(v, 20.0);
                    System.out.println(details);
                    System.out.println("Fare for 20 km: GH₵" + fare);
                } catch (ReflectiveOperationException e) {
                    System.out.println(v);
                }
            }
            System.out.println();
        }
    }
}
    

