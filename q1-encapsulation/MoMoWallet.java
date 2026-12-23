/*
 * Name:Anass Abdallah
 * Student ID:22486389
 * Question: 1
 */

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;

    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;
    
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        this.balance = 0.0;
        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Phone number must have 10 digits starting with 0");
        }
        if (pin == null || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("PIN must be a 4-digit number");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
    }

}

