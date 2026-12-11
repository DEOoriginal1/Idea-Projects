public class Account{

    private int balance = 0;
    private String pin;

    public Account(String name, String pin) {
        this.pin = pin;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        if(amount > 0) balance += amount;
    }


    public void withdraw(String pin, int amount) {
        if(pin.equals(this.pin) && balance > amount) balance -= amount;
    }


    public void changePin(String oldPin, String newPin) {
        this.pin.equals(newPin);

    }
}