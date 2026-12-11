import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CountingNumbersTest {

    CountingNumbers numbers;

    @BeforeEach
    public void setUp(){
        numbers = new CountingNumbers();
    }

    @Test
    public void testThatArrayIsEmpty(){
        assertTrue(numbers.isEmpty());

    }

}