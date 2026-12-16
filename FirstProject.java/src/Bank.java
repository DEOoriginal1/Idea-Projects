import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accounts = new ArrayList<>();
    private long nextAccountNumber = 1000000000;

    public Account createAccount(String name, String pin) {
        String accountNumber = String.valueOf(nextAccountNumber++);

        Account newAccount = new Account(accountNumber, name, pin);
        accounts.add(newAccount);

        return newAccount;
    }

    public Account findAccount(String accountNumber) {
        for (Account currentAccount : accounts) {
            if (currentAccount.getAccountNumber().equals(accountNumber)) {
                return currentAccount;
            }
        }

        return null;
    }

    public boolean removeAccount(String accountNumber) {
        Account accountToRemove = findAccount(accountNumber);

        if (accountToRemove != null) {
            accounts.remove(accountToRemove);
            return true;
        }

        return false;
    }

    public boolean transfer(String senderAccountNumber, String receiverAccountNumber, String pin, int amount) {

        Account sender = findAccount(senderAccountNumber);
        Account receiver = findAccount(receiverAccountNumber);

        if (sender == null || receiver == null) {
            System.out.println("Account not found.");
            return false;
        }

        if (sender == receiver) {
            System.out.println("Cannot transfer to the same account.");
            return false;
        }

        if (sender.withdraw(pin, amount)) {
            receiver.deposit(amount);
            System.out.println("Transfer successful.");
            return true;
        }

        return false;
    }

    public int getNumberOfAccounts() {
        return accounts.size();
    }

    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts);
    }
}