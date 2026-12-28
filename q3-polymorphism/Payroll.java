/*
 * Name: Anass Abdallah
 * Student ID: 22486389
 * Question: 3
 */

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee employee : staff) {
            total += employee.calculatePay();
        }
        return total;
    }
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.1; 
    }
    public static double calculateBonus(Employee e, double percent) {
        double bonus = e.calculatePay() * percent / 100;
        return bonus;
    }
public static String describe(Employee e) {

    if (e instanceof HourlyEmployee h) {
        return "Hours worked: " + h.getHoursWorked();
    }

    if (e instanceof CommissionEmployee c) {
        return "Sales: GHS " + c.getSalesTotal() ;
    }

    return "Employee Pay Is Fixed";
}
}