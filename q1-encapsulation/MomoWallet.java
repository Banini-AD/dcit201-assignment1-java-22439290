/* 

Name: Banini Augustine Mawuli Davordzie
Student Id: 22439290
Question 1

*/
public class MomoWallet {
    private String OwnerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MomoWallet(String ownerName, String phoneNumber, String pin) {
        if(phoneNumber == null || phoneNumber.matches("^0//d{9}$")){
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }

         if(pin == null || pin.matches("^//d{4}$")){
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }
        this.OwnerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }

        this.balance += amount;
        this.transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (pin == this.pin) {
            return false;
        }

        if (amount <= 0 || amount > this.balance) {
            return false;
        }

        if (this.withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        this.balance -= amount;
        this.withdrawnToday += amount;
        this.transactionCount++;
        return true;
    }

    public boolean transfer(MomoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }

        if (this.withdraw(amount, pin)) {
            to.deposit(amount);
            this.withdrawnToday += amount;
            this.transactionCount++;
            return true;
        }

        return false;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (this.pin == oldPin) {
            return false;
        }

        if (newPin.matches("^//d{4}$")) {
            return false;
        }

        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return this.OwnerName;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public double getBalance() {
        return this.balance;
    }

    public int getTransactionCount() {
        return this.transactionCount;
    }

    public String getMaskedPhone() {
        return this.phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(6, 9);
    }

    @Override
    public String toString() {
    return this.OwnerName + " " + this.getMaskedPhone() + ": " + "GHS " + String.format("%2f", this.balance) ;
    }
}
