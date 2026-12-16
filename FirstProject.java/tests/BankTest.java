import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class BankTest {

    Bank DEOBank;

    @BeforeEach
    public void setUp() {
        DEOBank = new Bank();
        DEOBank.createAccount("DEO", "1234");
    }

    @Test
    public void testThatBankStartsWithZeroAccounts() {
        Bank newBank = new Bank();

        assertEquals(0, newBank.getNumberOfAccounts());
    }

    @Test
    public void testThatBankCanCreateAnAccount() {
        DEOBank.createAccount("David", "5678");

        assertEquals(2, DEOBank.getNumberOfAccounts());
    }

    @Test
    public void testThatBankGeneratesSequentialAccountNumbers() {
        DEOBank.createAccount("David", "5678");

        assertEquals("1000000000", DEOBank.getAllAccounts().get(0).getAccountNumber());
        assertEquals("1000000001", DEOBank.getAllAccounts().get(1).getAccountNumber());
    }

    @Test
    public void testThatBankCanCreateMultipleAccounts() {
        DEOBank.createAccount("David", "5678");
        DEOBank.createAccount("Mary", "4321");

        assertEquals(3, DEOBank.getNumberOfAccounts());
    }

    @Test
    public void testThatBankCanFindAnExistingAccount() {
        assertEquals(DEOBank.getAllAccounts().get(0), DEOBank.findAccount("1000000000"));
    }

    @Test
    public void testThatBankReturnsNullWhenAccountDoesNotExist() {

        assertEquals(null, DEOBank.findAccount("9999999999"));
    }

    @Test
    public void testThatBankCanRemoveAnExistingAccount() {
        DEOBank.removeAccount("1000000000");

        assertEquals(0, DEOBank.getNumberOfAccounts());
    }

    @Test
    public void testThatBankReturnsFalseWhenRemovingNonexistentAccount() {
        DEOBank.removeAccount("9999999999");

        assertEquals(1, DEOBank.getNumberOfAccounts());
    }

    @Test
    public void testThatBankReturnsAllItsAccounts() {
        assertEquals(1, DEOBank.getAllAccounts().size());
        assertEquals("John", DEOBank.getAllAccounts().get(0).getName());
    }

    @Test
    public void testThatModifyingReturnedAccountListDoesNotChangeBankAccounts() {
        DEOBank.getAllAccounts().clear();

        assertEquals(1, DEOBank.getNumberOfAccounts());
    }

    @Test
    public void testThatBankCanTransferMoneyBetweenAccounts() {
        DEOBank.createAccount("David", "5678");
        DEOBank.getAllAccounts().get(0).deposit(1000);

        DEOBank.transfer("1000000000", "1000000001", "1234", 500);

        assertEquals(500, DEOBank.getAllAccounts().get(0).getBalance());
        assertEquals(500, DEOBank.getAllAccounts().get(1).getBalance());
    }

    @Test
    public void testThatTransferFailsWhenSenderAccountDoesNotExist() {
        DEOBank.createAccount("David", "5678");

        DEOBank.transfer("9999999999", "1000000001", "1234", 500);

        assertEquals(0, DEOBank.getAllAccounts().get(1).getBalance());
    }

    @Test
    public void testThatTransferFailsWhenReceiverAccountDoesNotExist() {
        DEOBank.getAllAccounts().get(0).deposit(1000);

        DEOBank.transfer("1000000000", "9999999999", "1234", 500);

        assertEquals(1000, DEOBank.getAllAccounts().get(0).getBalance());
    }

    @Test
    public void testThatTransferFailsWhenBothAccountsDoNotExist() {
        DEOBank.transfer("9999999999", "8888888888", "1234", 500);
    }

    @Test
    public void testThatTransferFailsWhenSenderAndReceiverAreTheSameAccount() {
        DEOBank.getAllAccounts().get(0).deposit(1000);

        DEOBank.transfer("1000000000", "1000000000", "1234", 500);

        assertEquals(1000, DEOBank.getAllAccounts().get(0).getBalance());
    }

    @Test
    public void testThatTransferFailsWhenIncorrectPinIsProvided() {
        DEOBank.createAccount("David", "5678");
        DEOBank.getAllAccounts().get(0).deposit(1000);

        DEOBank.transfer("1000000000", "1000000001", "9999", 500);

        assertEquals(1000, DEOBank.getAllAccounts().get(0).getBalance());
        assertEquals(0, DEOBank.getAllAccounts().get(1).getBalance());
    }

    @Test
    public void testThatTransferFailsWhenSenderHasInsufficientFunds() {
        DEOBank.createAccount("David", "5678");
        DEOBank.getAllAccounts().get(0).deposit(200);

        DEOBank.transfer("1000000000", "1000000001", "1234", 500);

        assertEquals(200, DEOBank.getAllAccounts().get(0).getBalance());
        assertEquals(0, DEOBank.getAllAccounts().get(1).getBalance());
    }

    @Test
    public void testThatTransferFailsWhenZeroAmountIsProvided() {
        DEOBank.createAccount("David", "5678");
        DEOBank.getAllAccounts().get(0).deposit(1000);

        DEOBank.transfer("1000000000", "1000000001", "1234", 0);

        assertEquals(1000, DEOBank.getAllAccounts().get(0).getBalance());
        assertEquals(0, DEOBank.getAllAccounts().get(1).getBalance());
    }

    @Test
    public void testThatTransferFailsWhenNegativeAmountIsProvided() {
        DEOBank.createAccount("David", "5678");
        DEOBank.getAllAccounts().get(0).deposit(1000);

        DEOBank.transfer("1000000000", "1000000001", "1234", -100);

        assertEquals(1000, DEOBank.getAllAccounts().get(0).getBalance());
        assertEquals(0, DEOBank.getAllAccounts().get(1).getBalance());
    }
}