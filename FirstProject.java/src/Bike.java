public class Bike {

    private boolean isOn;
    private int speed;

    public Bike() {
        this(0);
    }

    public Bike(int initialSpeed) {
        if (initialSpeed < 0) {
            throw new IllegalArgumentException("Speed cannot be negative");
        }

        this.isOn = false;
        this.speed = initialSpeed;
    }

    public void turnOn() {
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
    }

    public boolean isOn() {
        return isOn;
    }

    public int getSpeed() {
        return speed;
    }

    public int getGear() {
        if (speed <= 20) {
            return 1;
        } else if (speed <= 30) {
            return 2;
        } else if (speed <= 40) {
            return 3;
        } else {
            return 4;
        }
    }

    public void accelerate() {
        if (!isOn) {
            return;
        }

        speed += getGear();
    }

    public void decelerate() {
        if (!isOn) {
            return;
        }

        speed -= getGear();

        if (speed < 0) {
            speed = 0;
        }
    }
}