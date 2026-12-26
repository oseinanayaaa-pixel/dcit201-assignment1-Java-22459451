// Name: Nana Yaa Agyeiwaa Osei | Student ID: 22459451 | Question: 1
public class WalletTest {
    public static class MoMoWallet {
        private String name;
        private String phoneNumber;
        private String pin;
        private double balance;
        private double dailyAmount;
        private int transactionCount;

        public MoMoWallet(String name, String phoneNumber, String pin) {
            if (!phoneNumber.matches("(?:024|020)\\d{7}")) {
                throw new IllegalArgumentException("Invalid phone number");
            }
            if (!pin.matches("\\d{4}")) {
                throw new IllegalArgumentException("Invalid PIN");
            }
            this.name = name;
            this.phoneNumber = phoneNumber;
            this.pin = pin;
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
            if (amount <= 0 || !pin.equals(enteredPin)) {
                return false;
            }
            if (balance < amount || dailyAmount + amount > 5000) {
                return false;
            }
            balance -= amount;
            dailyAmount += amount;
            transactionCount++;
            return true;
        }

        public boolean transfer(MoMoWallet receiver, double amount, String enteredPin) {
            if (receiver == null || receiver == this || amount <= 0 || !pin.equals(enteredPin)) {
                return false;
            }
            if (balance < amount || dailyAmount + amount > 5000) {
                return false;
            }
            balance -= amount;
            dailyAmount += amount;
            receiver.balance += amount;
            transactionCount++;
            receiver.transactionCount++;
            return true;
        }

        public boolean changePin(String oldPin, String newPin) {
            if (!pin.equals(oldPin) || !newPin.matches("\\d{4}")) {
                return false;
            }
            pin = newPin;
            transactionCount++;
            return true;
        }

        public int getTransactionCount() {
            return transactionCount;
        }

        @Override
        public String toString() {
            return name + " | " + phoneNumber + " | Balance: " + String.format("%.1f", balance);
        }
    }

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit (true): " + ama.deposit(10000));
        System.out.println("Invalid deposit (false): " + ama.deposit(-50));
        System.out.println("Wrong PIN (false): " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500 (true): " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300 (true): " + ama.transfer(kofi, 300, "1234"));
        System.out.println("More than balance (false): " + kofi.withdraw(1000, "5678"));
        System.out.println("Over daily limit (false): " + ama.withdraw(4500, "1234"));
        System.out.println("Null receiver (false): " + ama.transfer(null, 10, "1234"));
        System.out.println("Same wallet (false): " + ama.transfer(ama, 10, "1234"));
        System.out.println("Change PIN (true): " + ama.changePin("1234", "4321"));
        System.out.println("Old PIN after change (false): " + ama.withdraw(10, "1234"));
        System.out.println("New PIN too short (false): " + ama.changePin("4321", "12"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1111");
            System.out.println("Invalid phone was accepted (wrong)");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        try {
            new MoMoWallet("Bad PIN", "0241111111", "12a4");
            System.out.println("Invalid PIN was accepted (wrong)");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
        System.out.println("Transactions: " + ama.getTransactionCount() + " and " + kofi.getTransactionCount());
    }
}
