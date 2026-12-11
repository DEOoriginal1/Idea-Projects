import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BikeTest {


    @Test
    public void bikeShouldTurnOn() {
        Bike bike = new Bike();

        bike.turnOn();

        assertTrue(bike.isOn());
    }


    @Test
    public void bikeShouldTurnOff() {
        Bike bike = new Bike();

        bike.turnOn();
        bike.turnOff();

        assertFalse(bike.isOn());
    }


    @Test
    public void bikeShouldAccelerateInGearOne() {
        Bike bike = new Bike(15);
        bike.turnOn();

        bike.accelerate();

        assertEquals(16, bike.getSpeed());
        assertEquals(1, bike.getGear());
    }


    @Test
    public void bikeShouldAccelerateInGearTwo() {
        Bike bike = new Bike(24);
        bike.turnOn();

        bike.accelerate();

        assertEquals(26, bike.getSpeed());
        assertEquals(2, bike.getGear());
    }


    @Test
    public void bikeShouldAccelerateInGearThree() {
        Bike bike = new Bike(35);
        bike.turnOn();

        bike.accelerate();

        assertEquals(38, bike.getSpeed());
        assertEquals(3, bike.getGear());
    }


    @Test
    public void bikeShouldAccelerateInGearFour() {
        Bike bike = new Bike(44);
        bike.turnOn();

        bike.accelerate();

        assertEquals(48, bike.getSpeed());
        assertEquals(4, bike.getGear());
    }


    @Test
    public void bikeShouldDecelerateInGearOne() {
        Bike bike = new Bike(15);
        bike.turnOn();

        bike.decelerate();

        assertEquals(14, bike.getSpeed());
    }


    @Test
    public void bikeShouldDecelerateInGearTwo() {
        Bike bike = new Bike(24);
        bike.turnOn();

        bike.decelerate();

        assertEquals(22, bike.getSpeed());
    }


    @Test
    public void bikeShouldDecelerateInGearThree() {
        Bike bike = new Bike(35);
        bike.turnOn();

        bike.decelerate();

        assertEquals(32, bike.getSpeed());
    }


    @Test
    public void bikeShouldDecelerateInGearFour() {
        Bike bike = new Bike(44);
        bike.turnOn();

        bike.decelerate();

        assertEquals(40, bike.getSpeed());
        assertEquals(3, bike.getGear());
    }


    @Test
    public void gearShouldChangeAutomaticallyAfterAcceleration() {
        Bike bike = new Bike(20);
        bike.turnOn();

        bike.accelerate();

        assertEquals(21, bike.getSpeed());
        assertEquals(2, bike.getGear());
    }


    @Test
    public void gearShouldChangeAutomaticallyAfterDeceleration() {
        Bike bike = new Bike(31);
        bike.turnOn();

        bike.decelerate();

        assertEquals(28, bike.getSpeed());
        assertEquals(2, bike.getGear());
    }


    @Test
    public void bikeShouldNotAccelerateWhenOff() {
        Bike bike = new Bike(15);

        bike.accelerate();

        assertEquals(15, bike.getSpeed());
    }


    @Test
    public void bikeShouldNotDecelerateWhenOff() {
        Bike bike = new Bike(15);

        bike.decelerate();

        assertEquals(15, bike.getSpeed());
    }


    @Test
    public void bikeSpeedShouldNotGoBelowZero() {
        Bike bike = new Bike(0);
        bike.turnOn();

        bike.decelerate();

        assertEquals(0, bike.getSpeed());
    }
}