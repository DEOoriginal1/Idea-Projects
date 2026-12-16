import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    Account account;

    @BeforeEach
    public void setUp() {
        account = new Account("1000000001", "John", "1234");
    }

    @Test
    public void testThatAccountStoresItsAccountNumber() {
        assertEquals("1000000001", account.getAccountNumber());
    }

    @Test
    public void testThatAccountStoresItsOwnersName() {
        assertEquals("John", account.getName());
    }

    @Test
    public void testThatNewAccountHasZeroBalance() {
        assertEquals(0, account.getBalance());
    }

    @Test
    public void testThatBalanceIncreasesWhenValidAmountIsDeposited() {
        account.deposit(500);

        assertEquals(500, account.getBalance());
    }

    @Test
    public void testThatBalanceDoesNotChangeWhenZeroIsDeposited() {
        account.deposit(0);

        assertEquals(0, account.getBalance());
    }

    @Test
    public void testThatBalanceDoesNotChangeWhenNegativeAmountIsDeposited() {
        account.deposit(-100);

        assertEquals(0, account.getBalance());
    }

    @Test
    public void testThatBalanceIncreasesWithMultipleDeposits() {
        account.deposit(500);
        account.deposit(300);

        assertEquals(800, account.getBalance());
    }

    @Test
    public void testThatBalanceDecreasesWhenValidWithdrawalIsMade() {
        account.deposit(500);

        assertTrue(account.withdraw("1234", 200));
        assertEquals(300, account.getBalance());
    }

    @Test
    public void testThatWithdrawalFailsWhenIncorrectPinIsProvided() {
        account.deposit(500);

        assertFalse(account.withdraw("9999", 200));
        assertEquals(500, account.getBalance());
    }

    @Test
    public void testThatWithdrawalFailsWhenZeroAmountIsProvided() {
        account.deposit(500);

        assertFalse(account.withdraw("1234", 0));
        assertEquals(500, account.getBalance());
    }

    @Test
    public void testThatWithdrawalFailsWhenNegativeAmountIsProvided() {
        account.deposit(500);

        assertFalse(account.withdraw("1234", -100));
        assertEquals(500, account.getBalance());
    }

    @Test
    public void testThatWithdrawalFailsWhenAmountExceedsAvailableBalance() {
        account.deposit(500);

        assertFalse(account.withdraw("1234", 600));
        assertEquals(500, account.getBalance());
    }

    @Test
    public void testThatEntireBalanceCanBeWithdrawn() {
        account.deposit(500);

        assertTrue(account.withdraw("1234", 500));
        assertEquals(0, account.getBalance());
    }

    @Test
    public void testThatCorrectPinAllowsBalanceToBeChecked() {
        account.deposit(500);

        account.checkBalance("1234");

        assertEquals(500, account.getBalance());
    }

    @Test
    public void testThatIncorrectPinDoesNotAllowBalanceToBeChecked() {
        account.deposit(500);

        account.checkBalance("9999");

        assertEquals(500, account.getBalance());
    }

    @Test
    public void testThatPinDoesNotChangeWhenIncorrectOldPinIsProvided() {
        account.deposit(500);

        account.changePin("9999", "5678");

        assertFalse(account.withdraw("5678", 100));
        assertTrue(account.withdraw("1234", 100));
    }

    @Test
    public void testThatPinDoesNotChangeWhenNewPinIsNull() {
        account.deposit(500);

        account.changePin("1234", null);

        assertFalse(account.withdraw("5678", 100));
        assertTrue(account.withdraw("1234", 100));
    }

    @Test
    public void testThatPinDoesNotChangeWhenNewPinHasInvalidLength() {
        account.deposit(500);

        account.changePin("1234", "567");

        assertFalse(account.withdraw("567", 100));
        assertTrue(account.withdraw("1234", 100));
    }

    @Test
    public void testThatPinChangesWhenCorrectOldPinAndValidNewPinAreProvided() {
        account.deposit(500);

        account.changePin("1234", "5678");

        assertFalse(account.withdraw("1234", 100));
        assertTrue(account.withdraw("5678", 100));
    }
}