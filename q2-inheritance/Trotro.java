// Name: VIVIAN ASARE AKU  |  Student ID: 22471971  |  Question 2
public class Trotro extends Vehicle {
    private String route;

    public Trotro(String reg, int capacity, double baseFare, String route) {
        super(reg, capacity, baseFare);
        this.route = route;
    }

    public double calculateFare(double km) {
        double baseFare = 0;
        return baseFare + 0.80 * km;
    }

    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}
