/*
 * Name:Anass Abdallah
 * Student ID:22486389
 * Question: 2
 */
public class VipBus extends IntercityBus {
    private boolean hasWifi;
    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }
    @Override
    public double calculateFare(double km){
        double fare = super.calculateFare(km);
       
        return fare*1.5;
    }
    @Override 
public String getDetails(){
        return super.getDetails() + " | Wifi: " + hasWifi;
    }
}
