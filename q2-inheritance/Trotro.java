
public class Trotro extends {
    private String route;
    private double baseFare;

    public Trotro(String reg, int capacity, double baseFare, String route) {
        super(reg, capacity, baseFare);
        this.baseFare = baseFare;
        this.route = route;
    }

    public double calculateFare(double km) {
        return baseFare + 0.80 * km;
    }

    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}
    

