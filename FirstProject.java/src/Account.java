public class Account {

    private int accountNumber;
    private String name;
    private int balance;
    private String pin;
    private int failedPinAttempts;
    private boolean locked;

    public Account(int accountNumber, String name, String pin) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.pin = pin;
        this.balance = 0;
        this.failedPinAttempts = 0;
        this.locked = false;
    }

    public int getBalance() {
        return balance;
    }

    public boolean isLocked() {
        return locked;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void validateAccountNumber(int enteredAccountNumber) {
        if (enteredAccountNumber != accountNumber) {
            throw new IllegalArgumentException("Invalid account number.");
        }
    }

    public void validatePin(String enteredPin) {
        if (locked) {
            throw new SecurityException("Your account is locked.");
        }

        if (enteredPin == null || !pin.equals(enteredPin)) {
            failedPinAttempts++;

            int remainingAttempts = 3 - failedPinAttempts;

            System.out.println(
                    "Incorrect PIN. You have " + remainingAttempts + " attempt(s) remaining."
            );

            if (failedPinAttempts >= 3) {
                locked = true;
                throw new SecurityException("Your account has been locked after three incorrect PIN attempts.");
            }

            throw new SecurityException("Incorrect PIN.");
        }

        failedPinAttempts = 0;
    }

    public void deposit(int enteredAccountNumber, int amount) {
        validateAccountNumber(enteredAccountNumber);

        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }

        balance += amount;
    }

    public void withdraw(int enteredAccountNumber, int amount, String enteredPin) {
        validateAccountNumber(enteredAccountNumber);
        validatePin(enteredPin);

        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new IllegalStateException("Insufficient funds.");
        }

        balance -= amount;
    }

    public int checkBalance(int enteredAccountNumber, String enteredPin) {
        validateAccountNumber(enteredAccountNumber);
        validatePin(enteredPin);

        return balance;
    }

    public void changePin(int enteredAccountNumber, String oldPin, String newPin) {
        validateAccountNumber(enteredAccountNumber);
        validatePin(oldPin);
        validateNewPin(newPin);

        this.pin = newPin;
    }

    public void validateNewPin(String newPin) {
        if (newPin == null || newPin.length() != 4) {
            throw new IllegalArgumentException("PIN must contain exactly four digits.");
        }

        for (int index = 0; index < newPin.length(); index++) {
            if (!Character.isDigit(newPin.charAt(index))) {
                throw new IllegalArgumentException("PIN must contain only digits.");
            }
        }
    }
}