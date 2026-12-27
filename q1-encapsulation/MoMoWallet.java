// Name: Nana Yaa Agyeiwaa Osei | Student ID: 22459451 | Question: 1
public class MoMoWallet {
    private String name;
    private String phoneNumber;
    private String pin;
    private double balance;
    private double dailyWithdrawn;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String name, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("Invalid PIN");
        }

        this.name = name;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.dailyWithdrawn = 0.0;
        this.transactionCount = 0;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {
        if (!pin.equals(enteredPin) || amount <= 0 || amount > balance
                || dailyWithdrawn + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        dailyWithdrawn += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet receiver, double amount, String enteredPin) {
        if (receiver == null || receiver == this) {
            return false;
        }
        if (!withdraw(amount, enteredPin)) {
            return false;
        }
        receiver.balance += amount;
        receiver.transactionCount++;
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin) || newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }
        pin = newPin;
        transactionCount++;
        return true;
    }

    @Override
    public String toString() {
        return "MoMoWallet[Name=" + name + ", Phone=" + phoneNumber
                + ", Balance=" + balance + "]";
    }
}
