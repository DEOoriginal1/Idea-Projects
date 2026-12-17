import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class AccountTest {

    Account account;

    @BeforeEach
    public void setUp() {
        account = new Account(123456789, "David", "1234");
    }

    @Test
    public void testThatAccountStartsWithZeroBalance() {

        assertEquals(0, account.getBalance());
        assertFalse(account.isLocked());
    }

    @Test
    public void testThatAccountAcceptsItsCorrectAccountNumber() {

        account.validateAccountNumber(account.getAccountNumber());

        assertTrue(true);
    }

    @Test
    public void testThatAccountRejectsAnIncorrectAccountNumber() {

        assertThrows(
                IllegalArgumentException.class,
                () -> account.validateAccountNumber(12345)
        );
    }

    @Test
    public void testThatCustomerCanDepositMoney() {

        account.deposit(account.getAccountNumber(), 5000);

        assertEquals(5000, account.getBalance());
    }

    @Test
    public void testThatAccountRejectsDepositWithIncorrectAccountNumber(){
        assertThrows(
                IllegalArgumentException.class,
                () -> account.deposit(12345, 5000)
        );

        assertEquals(0, account.getBalance());
    }

    @Test
    public void testThatAccountRejectsZeroDeposit() {
        assertThrows(
                IllegalArgumentException.class,
                () -> account.deposit(account.getAccountNumber(), 0)
        );
    }

    @Test
    public void testThatAccountRejectsNegativeDeposit() {

        assertThrows(
                IllegalArgumentException.class,
                () -> account.deposit(account.getAccountNumber(), -500)
        );
    }

    @Test
    public void testThatCustomerCanWithdrawMoney() {
        int accountNumber = account.getAccountNumber();

        account.deposit(accountNumber, 5000);
        account.withdraw(accountNumber, 2000, "1234");

        assertEquals(3000, account.getBalance());
    }

    @Test
    public void testThatAccountRejectsWithdrawalWithIncorrectAccountNumber() {

        assertThrows(
                IllegalArgumentException.class,
                () -> account.withdraw(12345, 1000, "1234")
        );
    }

    @Test
    public void testThatAccountRejectsWithdrawalWithIncorrectPin() {
        int accountNumber = account.getAccountNumber();

        account.deposit(accountNumber, 5000);

        assertThrows(
                SecurityException.class,
                () -> account.withdraw(accountNumber, 1000, "9999")
        );

        assertEquals(5000, account.getBalance());
    }

    @Test
    public void testThatAccountRejectsWithdrawalWithNullPin() {

        assertThrows(
                SecurityException.class,
                () -> account.withdraw(account.getAccountNumber(), 1000, null)
        );
    }

    @Test
    public void testThatAccountRejectsZeroWithdrawal() {
        int accountNumber = account.getAccountNumber();

        account.deposit(accountNumber, 5000);

        assertThrows(
                IllegalArgumentException.class,
                () -> account.withdraw(accountNumber, 0, "1234")
        );
    }

    @Test
    public void testThatAccountRejectsNegativeWithdrawal() {;
        int accountNumber = account.getAccountNumber();

        account.deposit(accountNumber, 5000);

        assertThrows(
                IllegalArgumentException.class,
                () -> account.withdraw(accountNumber, -1000, "1234")
        );
    }

    @Test
    public void testThatAccountRejectsWithdrawalWhenFundsAreInsufficient() {
        int accountNumber = account.getAccountNumber();

        account.deposit(accountNumber, 1000);

        assertThrows(
                IllegalStateException.class,
                () -> account.withdraw(accountNumber, 2000, "1234")
        );

        assertEquals(1000, account.getBalance());
    }

    @Test
    public void testThatCustomerCanCheckBalance() {
        int accountNumber = account.getAccountNumber();

        account.deposit(accountNumber, 5000);

        assertEquals(5000, account.checkBalance(accountNumber, "1234"));
    }

    @Test
    public void testThatAccountRejectsBalanceCheckWithIncorrectAccountNumber() {
        assertThrows(
                IllegalArgumentException.class,
                () -> account.checkBalance(12345, "1234")
        );
    }

    @Test
    public void testThatAccountRejectsBalanceCheckWithIncorrectPin() {

        assertThrows(
                SecurityException.class,
                () -> account.checkBalance(account.getAccountNumber(), "9999")
        );
    }

    @Test
    public void testThatCorrectPinResetsFailedPinAttempts() {
        int accountNumber = account.getAccountNumber();

        assertThrows(
                SecurityException.class,
                () -> account.validatePin("9999")
        );

        assertThrows(
                SecurityException.class,
                () -> account.validatePin("9999")
        );

        account.validatePin("1234");

        assertThrows(
                SecurityException.class,
                () -> account.validatePin("9999")
        );

        assertThrows(
                SecurityException.class,
                () -> account.validatePin("9999")
        );

        assertFalse(account.isLocked());
    }

    @Test
    public void testThatAccountLocksAfterThreeIncorrectPinAttempts() {

        assertThrows(
                SecurityException.class,
                () -> account.validatePin("9999")
        );

        assertThrows(
                SecurityException.class,
                () -> account.validatePin("9999")
        );

        assertThrows(
                SecurityException.class,
                () -> account.validatePin("9999")
        );

        assertTrue(account.isLocked());
    }

    @Test
    public void testThatLockedAccountRejectsCorrectPin() {
        assertThrows(SecurityException.class,
                () -> account.validatePin("9999"));

        assertThrows(SecurityException.class,
                () -> account.validatePin("9999"));

        assertThrows(SecurityException.class,
                () -> account.validatePin("9999"));

        assertThrows(
                SecurityException.class,
                () -> account.validatePin("1234")
        );
    }

    @Test
    public void testThatCustomerCanChangePin() {
        int accountNumber = account.getAccountNumber();

        account.changePin(accountNumber, "1234", "5678");

        assertEquals(0, account.checkBalance(accountNumber, "5678"));
    }

    @Test
    public void testThatAccountRejectsPinChangeWithIncorrectAccountNumber() {

        assertThrows(
                IllegalArgumentException.class,
                () -> account.changePin(12345, "1234", "5678")
        );
    }

    @Test
    public void testThatAccountRejectsPinChangeWithIncorrectOldPin() {

        assertThrows(
                SecurityException.class,
                () -> account.changePin(account.getAccountNumber(), "9999", "5678")
        );
    }

    @Test
    public void testThatAccountRejectsNullNewPin() {

        assertThrows(
                IllegalArgumentException.class,
                () -> account.validateNewPin(null)
        );
    }

    @Test
    public void testThatAccountRejectsNewPinWithIncorrectLength() {

        assertThrows(
                IllegalArgumentException.class,
                () -> account.validateNewPin("567")
        );
    }

    @Test
    public void testThatAccountRejectsNewPinContainingLetters() {

        assertThrows(
                IllegalArgumentException.class,
                () -> account.validateNewPin("56A8")
        );
    }

    @Test
    public void testThatAccountAcceptsNewPinContainingOnlyDigits() {

        account.validateNewPin("5678");

        assertTrue(true);
    }

    @Test
    public void testThatLockedAccountCannotWithdrawMoney() {
        int accountNumber = account.getAccountNumber();

        account.deposit(accountNumber, 5000);

        assertThrows(SecurityException.class,
                () -> account.validatePin("9999"));

        assertThrows(SecurityException.class,
                () -> account.validatePin("9999"));

        assertThrows(SecurityException.class,
                () -> account.validatePin("9999"));

        assertThrows(
                SecurityException.class,
                () -> account.withdraw(accountNumber, 1000, "1234")
        );

        assertEquals(5000, account.getBalance());
    }

    @Test
    public void testThatLockedAccountCannotChangePin() {

        assertThrows(SecurityException.class,
                () -> account.validatePin("9999"));

        assertThrows(SecurityException.class,
                () -> account.validatePin("9999"));

        assertThrows(SecurityException.class,
                () -> account.validatePin("9999"));

        assertThrows(
                SecurityException.class,
                () -> account.changePin(account.getAccountNumber(), "1234", "5678")
        );
    }
}