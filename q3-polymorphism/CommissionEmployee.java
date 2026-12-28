/*
 * Name: Anass Abdallah
 * Student ID: 22486389
 * Question: 3
 */

public class CommissionEmployee  extends Employee {
 private double salesTotal;
    private double commissionRate;
   

    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.commissionRate = commissionRate;
        this.salesTotal = salesTotal;
    }
    public double getSalesTotal() {
        return salesTotal;
    }
   
    
    @Override
    public double calculatePay() {
        return super.calculatePay() + commissionRate * salesTotal;
    }
    @Override
    public String getRole() {
        return "Commission";
    }
}
