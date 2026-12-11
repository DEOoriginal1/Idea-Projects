import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AirConditionerTest {



    @Test
    public void testTurnOn() {

        AirConditioner ac = new AirConditioner();

        ac.turnOn();

        assertTrue(ac.isOn());

    }




    @Test
    public void testTurnOff() {

        AirConditioner ac = new AirConditioner();

        ac.turnOn();

        ac.turnOff();

        assertFalse(ac.isOn());

    }




    @Test
    public void testIncreaseTemperature() {

        AirConditioner ac = new AirConditioner();

        ac.turnOn();

        int initialTemperature = ac.getTemperature();

        ac.increaseTemperature();

        assertEquals(initialTemperature + 1, ac.getTemperature());

    }




    @Test
    public void testDecreaseTemperature() {

        AirConditioner ac = new AirConditioner();

        ac.turnOn();

        int initialTemperature = ac.getTemperature();

        ac.decreaseTemperature();

        assertEquals(initialTemperature - 1, ac.getTemperature());

    }




    @Test
    public void testMaximumTemperature() {

        AirConditioner ac = new AirConditioner();

        ac.turnOn();

        int targetTemperature = 30;

        for (int index = ac.getTemperature(); index < targetTemperature; index++) {

            ac.increaseTemperature();

        }

        assertEquals(30, ac.getTemperature());

        ac.increaseTemperature();

        assertEquals(30, ac.getTemperature());

    }




    @Test
    public void testMinimumTemperature() {

        AirConditioner ac = new AirConditioner();

        ac.turnOn();

        int targetTemperature = 16;

        for (int index = ac.getTemperature(); index > targetTemperature; index--) {

            ac.decreaseTemperature();

        }

        assertEquals(16, ac.getTemperature());

        ac.decreaseTemperature();

        assertEquals(16, ac.getTemperature());

    }

}