import java.util.ArrayList;

public class Bank {

    private int nextAccountNumber = 1000000000;

    private ArrayList<Account> accounts = new ArrayList<>();
    private ArrayList<Integer> accountNumbers = new ArrayList<>();
    private ArrayList<String> accountNames = new ArrayList<>();

    public Account createAccount(String name, String pin) {
        Account account = new Account(nextAccountNumber++, name, pin);

        accounts.add(account);
        accountNumbers.add(account.getAccountNumber());
        accountNames.add(name);

        return account;
    }

    public int getNumberOfAccounts() {
        return accounts.size();
    }

    private Account findAccount(int accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        throw new IllegalArgumentException("Account does not exist.");
    }

    public void deposit(int accountNumber, int amount) {
        Account account = findAccount(accountNumber);
        account.deposit(accountNumber, amount);
    }

    public void withdraw(int accountNumber, int amount, String pin) {
        Account account = findAccount(accountNumber);
        account.withdraw(accountNumber, amount, pin);
    }

    public int checkBalance(int accountNumber, String pin) {
        Account account = findAccount(accountNumber);
        return account.checkBalance(accountNumber, pin);
    }

    public void transfer(int senderAccountNumber, int receiverAccountNumber, int amount, String pin) {
        Account sender = findAccount(senderAccountNumber);
        Account receiver = findAccount(receiverAccountNumber);

        sender.withdraw(senderAccountNumber, amount, pin);
        receiver.deposit(receiverAccountNumber, amount);
    }
}