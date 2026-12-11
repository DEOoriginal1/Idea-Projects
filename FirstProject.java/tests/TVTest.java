import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TVTest {

    @Test
    public void testTurnOn() {

        TV tv = new TV();

        tv.turnOn();

        assertTrue(tv.isOn());
    }

    @Test
    public void testTurnOff() {

        TV tv = new TV();
        tv.turnOn();

        tv.turnOff();

        assertFalse(tv.isOn());
    }

    @Test
    public void testIncreaseVolume() {

        TV tv = new TV();
        tv.turnOn();

        int initialVolume = tv.getVolume();

        tv.increaseVolume();

        assertEquals(initialVolume + 1, tv.getVolume());
    }


    @Test
    public void testDecreaseVolume() {

        TV tv = new TV();
        tv.turnOn();

        tv.increaseVolume();
        tv.increaseVolume();

        int initialVolume = tv.getVolume();

        tv.decreaseVolume();

        assertEquals(initialVolume - 1, tv.getVolume());
    }

    @Test
    public void testChangeChannel() {

        TV tv = new TV();
        tv.turnOn();

        int initialChannel = tv.getChannel();

        tv.changeChannel(5);

        assertNotEquals(initialChannel, tv.getChannel());
        assertEquals(5, tv.getChannel());
    }


    @Test
    public void testInvalidChannel() {

        TV tv = new TV();
        tv.turnOn();
        tv.changeChannel(5);

        int initialChannel = tv.getChannel();

        tv.changeChannel(150);

        assertEquals(initialChannel, tv.getChannel());
    }

}