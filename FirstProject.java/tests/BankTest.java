import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankTest {

    Bank DEOBank;
    Account account;

    @BeforeEach
    public void setUp() {
        DEOBank = new Bank();
        account = DEOBank.createAccount("David", "1234");
    }

    @Test
    public void testThatBankCanCreateAnAccount() {
        assertEquals(1, DEOBank.getNumberOfAccounts());
    }

    @Test
    public void testThatBankCanCreateMultipleAccounts() {
        DEOBank.createAccount("John", "5678");
        DEOBank.createAccount("James", "4321");

        assertEquals(3, DEOBank.getNumberOfAccounts());
    }

    @Test
    public void testThatBankCanDepositMoneyIntoAnAccount() {
        DEOBank.deposit(1000000000, 5000);

        assertEquals(5000, account.getBalance());
    }

    @Test
    public void testThatBankRejectsDepositIntoAnAccountThatDoesNotExist() {
        assertThrows(
                IllegalArgumentException.class, () -> DEOBank.deposit(12345, 5000));
    }

    @Test
    public void testThatBankRejectsInvalidDepositAmount() {
        assertThrows(IllegalArgumentException.class, () -> DEOBank.deposit(1000000000, 0));
    }

    @Test
    public void testThatBankCanWithdrawMoneyFromAnAccount() {
        DEOBank.deposit(1000000000, 5000);

        DEOBank.withdraw(1000000000, 2000, "1234");

        assertEquals(3000, account.getBalance());
    }

    @Test
    public void testThatBankRejectsWithdrawalFromAnAccountThatDoesNotExist() {
        assertThrows(IllegalArgumentException.class, () -> DEOBank.withdraw(12345, 1000, "1234"));
    }

    @Test
    public void testThatBankRejectsWithdrawalWithIncorrectPin() {
        DEOBank.deposit(1000000000, 5000);

        assertThrows(SecurityException.class, () -> DEOBank.withdraw(1000000000, 1000, "9999"));

        assertEquals(5000, account.getBalance());
    }

    @Test
    public void testThatBankRejectsWithdrawalWithInsufficientFunds() {
        DEOBank.deposit(1000000000, 1000);

        assertThrows(IllegalStateException.class, () -> DEOBank.withdraw(1000000000, 2000, "1234"));

        assertEquals(1000, account.getBalance());
    }

    @Test
    public void testThatBankCanCheckAccountBalance() {
        DEOBank.deposit(1000000000, 5000);

        assertEquals(5000, DEOBank.checkBalance(1000000000, "1234"));}

    @Test
    public void testThatBankRejectsBalanceCheckForAccountThatDoesNotExist() {
        assertThrows(IllegalArgumentException.class, () -> DEOBank.checkBalance(12345, "1234"));
    }

    @Test
    public void testThatBankRejectsBalanceCheckWithIncorrectPin() {
        assertThrows(SecurityException.class, () -> DEOBank.checkBalance(1000000000, "9999"));
    }

    @Test
    public void testThatBankCanTransferMoneyBetweenAccounts() {
        Account receiver = DEOBank.createAccount("John", "5678");

        DEOBank.deposit(1000000000, 5000);

        DEOBank.transfer(1000000000, 1000000001, 2000, "1234");

        assertEquals(3000, account.getBalance());
        assertEquals(2000, receiver.getBalance());
    }

    @Test
    public void testThatBankRejectsTransferFromAnAccountThatDoesNotExist() {
        Account receiver = DEOBank.createAccount("John", "5678");

        assertThrows(IllegalArgumentException.class, () -> DEOBank.transfer(
                        12345, 1000000001, 1000, "1234"));
    }

    @Test
    public void testThatBankRejectsTransferToAnAccountThatDoesNotExist() {
        DEOBank.deposit(1000000000, 5000);

        assertThrows(IllegalArgumentException.class, () -> DEOBank.transfer( 1000000000,
                        12345, 1000, "1234"));

        assertEquals(5000, account.getBalance());
    }

    @Test
    public void testThatBankRejectsTransferWithIncorrectPin() {
        Account receiver = DEOBank.createAccount("John", "5678");

        DEOBank.deposit(1000000000, 5000);

        assertThrows(SecurityException.class, () -> DEOBank.transfer(
                        1000000000, 1000000001, 1000, "9999"));

        assertEquals(5000, account.getBalance());
        assertEquals(0, receiver.getBalance());
    }

    @Test
    public void testThatBankRejectsTransferWhenSenderHasInsufficientFunds() {
        Account receiver = DEOBank.createAccount("John", "5678");

        DEOBank.deposit(1000000000, 1000);

        assertThrows(IllegalStateException.class, () -> DEOBank.transfer(
                        1000000000, 1000000001,
                        2000, "1234"));

        assertEquals(1000, account.getBalance());
        assertEquals(0, receiver.getBalance());
    }

    @Test
    public void testThatBankRejectsTransferOfZeroAmount() {
        Account receiver = DEOBank.createAccount("John", "5678");

        assertThrows(IllegalArgumentException.class, () -> DEOBank.transfer(
                        1000000000, 1000000001,
                        0, "1234"));
    }
}