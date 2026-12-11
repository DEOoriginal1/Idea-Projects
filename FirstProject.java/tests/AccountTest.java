import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

     Account userAccount;

    @BeforeEach
    public void setUp(){
        userAccount = new Account("David", "1234");
    }

    @Test
    public void testAccountIs_zero(){;
        assertEquals(0, userAccount.getBalance());
    }

    @Test
    public void testAccountBalanceIs_5K_afterDepositing_5k(){
        assertEquals(0, userAccount.getBalance());

        userAccount.deposit(5_000);
        assertEquals(5_000, userAccount.getBalance());

    }

    @Test
    public void testThatAccountBalanceIs2k_afterWithdrawing_3k(){
        assertEquals(0, userAccount.getBalance());

        userAccount.deposit(5000);
        assertEquals(5_000, userAccount.getBalance());

        userAccount.withdraw("1234", 2_000);
        assertEquals(3_000, userAccount.getBalance());
    }

    @Test
    public void testThatYouCantDepositNegativeAmount(){
        assertEquals(0, userAccount.getBalance());

        userAccount.deposit(-5000);
        assertEquals(0, userAccount.getBalance());

    }

    @Test
    public void testThatICanChangeMyPinWhenIForgetMyPin(){
        assertEquals(0, userAccount.getBalance());

        userAccount.deposit(50000);
        assertEquals(50000, userAccount.getBalance());
        userAccount.changePin("1234", "2222");


    }









}