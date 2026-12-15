public class Account {

    private String name;
    private int balance;
    private String pin;

    public Account(String name, String pin) {
        this.name = name;
        this.pin = pin;
        this.balance = 0;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(String pin, int amount) {
        if (!this.pin.equals(pin)) {
            System.out.println("Incorrect PIN.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return;
        }

        balance -= amount;
        System.out.println("Withdrawal successful.");
    }

    public void checkBalance(String pin) {
        if (this.pin.equals(pin)) {
            System.out.println("Your balance is: " + balance);
        } else {
            System.out.println("Incorrect PIN.");
        }
    }

    public void changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin)) {
            System.out.println("Incorrect old PIN.");
            return;
        }

        if (newPin == null || newPin.length() != 4) {
            System.out.println("PIN must be 4 characters.");
            return;
        }

        this.pin = newPin;
        System.out.println("PIN successfully changed.");
    }
}