import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    Account account;

    @BeforeEach
    void setUp() {
        account = new Account("David", "1234");
    }


    @Test
    void testThatAccountStartsWithZeroBalance() {
        assertEquals(0, account.getBalance());
    }

    @Test
    void testThatBalanceIncreasesWhenValidAmountIsDeposited() {
        account.deposit(5000);

        assertEquals(5000, account.getBalance());
    }

    @Test
    void testThatBalanceDoesNotIncreaseWhenNegativeAmountIsDeposited() {
        account.deposit(-500);

        assertEquals(0, account.getBalance());
    }

    @Test
    void testThatBalanceDecreasesWhenWithdrawalIsSuccessful() {
        account.deposit(5000);
        account.withdraw("1234", 2000);

        assertEquals(3000, account.getBalance());
    }

    @Test
    void testThatWithdrawalFailsWhenIncorrectPinIsProvided() {
        account.deposit(5000);
        account.withdraw("9999", 2000);

        assertEquals(5000, account.getBalance());
    }

    @Test
    void testThatWithdrawalFailsWhenAmountIsZero() {
        account.deposit(5000);
        account.withdraw("1234", 0);

        assertEquals(5000, account.getBalance());
    }

    @Test
    void testThatWithdrawalFailsWhenAmountIsNegative() {
        account.deposit(5000);
        account.withdraw("1234", -500);

        assertEquals(5000, account.getBalance());
    }

    @Test
    void testThatWithdrawalFailsWhenBalanceIsInsufficient() {
        account.deposit(1000);
        account.withdraw("1234", 2000);

        assertEquals(1000, account.getBalance());
    }

    @Test
    void testThatAccountHolderCanCheckBalanceWithCorrectPin() {
        account.deposit(5000);
        account.checkBalance("1234");

        assertEquals(5000, account.getBalance());
    }

    @Test
    void testThatAccountBalanceRemainsUnchangedWhenIncorrectPinIsUsedToCheckBalance() {
        account.checkBalance("9999");

        assertEquals(0, account.getBalance());
    }

    @Test
    void testThatAccountHolderCanChangePinWithCorrectOldPin() {
        account.changePin("1234", "5678");
        account.deposit(1000);
        account.withdraw("5678", 500);

        assertEquals(500, account.getBalance());
    }

    @Test
    void testThatPinDoesNotChangeWhenIncorrectOldPinIsProvided() {
        account.changePin("9999", "5678");
        account.deposit(1000);
        account.withdraw("5678", 500);

        assertEquals(1000, account.getBalance());
    }

    @Test
    void testThatPinDoesNotChangeWhenNewPinIsNull() {
        account.changePin("1234", null);
        account.deposit(1000);
        account.withdraw("1234", 500);

        assertEquals(500, account.getBalance());
    }

    @Test
    void testThatPinDoesNotChangeWhenNewPinHasInvalidLength() {
        account.changePin("1234", "567");
        account.deposit(1000);
        account.withdraw("1234", 500);

        assertEquals(500, account.getBalance());
    }
}