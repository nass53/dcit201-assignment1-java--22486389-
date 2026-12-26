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


public boolean deposit(double amount) {
    if (amount <= 0 || !Double.isFinite(amount)) {
        return false;
    }
    balance += amount;
    transactionCount++;
    return true;
}

public boolean withdraw(double amount, String pin) {

    if (pin == null || !pin.equals(this.pin)) {
        return false;
    }

    if (amount <= 0 || !Double.isFinite(amount)) {
        return false;
    }

    if (amount > balance) {
        return false;
    }

    if (withdrawnToday + amount > DAILY_LIMIT) {
        return false;
    }

    balance -= amount;
    withdrawnToday += amount;
    transactionCount++;

    return true;
}

public boolean transfer(MoMoWallet to, double amount, String pin) {

    if (to == null || to == this) {
        return false;
    }

    if (amount <= 0 || !Double.isFinite(amount)) {
        return false;
    }

    if (!withdraw(amount, pin)) {
        return false;
    }
    return to.deposit(amount);
}

public boolean changePin(String oldPin, String newPin) {
    if (oldPin == null || !oldPin.equals(this.pin)) {
        return false;
    }
    if (newPin == null || !newPin.matches("[0-9]{4}")) {
        return false;
    }
    this.pin = newPin;
    return true;
}
public String getOwnerName() {
    return ownerName;}

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public double getBalance() {
        return balance;
    }
    public int getTransactionCount() {
        return transactionCount;
    }
public String getMaskedPhone() {
    return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
}

@Override
public String toString() {
    return ownerName + " (" + getMaskedPhone() + "): GHS "
            + String.format(java.util.Locale.US, "%.2f", balance);
}


}