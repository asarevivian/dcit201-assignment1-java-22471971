// Name: VIVIAN ASARE AKU  |  Student ID: 22471971  |  Question 3
public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate; // 0.05 means 5%

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() { return salesTotal; }

    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    public String getRole() { return "Commission"; }
}
