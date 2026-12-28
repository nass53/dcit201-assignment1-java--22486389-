/*
 * Name: Anass Abdallah
 * Student ID: 22486389
 * Question: 3
 */
public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0); 
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
public double getHoursWorked() {
        return hoursWorked;
    }
    @Override
    public double calculatePay() {
        if (hoursWorked<=160) {
            return hourlyRate * hoursWorked;
        } else {
            double extraHours = hoursWorked - 160;
            
            return (hourlyRate * 160) + (hourlyRate * 1.5 * extraHours);
        }
    
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}