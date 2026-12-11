public class TV {

    private boolean isOn;
    private int volume;
    private int channel;

    public TV() {
        isOn = false;
        volume = 10;
        channel = 1;
    }


    public void turnOn() {
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
    }

    public void increaseVolume() {
        if (isOn) {
            volume++;
        }
    }

    public void decreaseVolume() {
        if (isOn && volume > 0) {
            volume--;
        }
    }

    public void changeChannel(int newChannel) {
        if (isOn && newChannel >= 1 && newChannel <= 100) {
            channel = newChannel;
        }
    }

    public boolean isOn() {
        return isOn;
    }

    public int getVolume() {
        return volume;
    }

    public int getChannel() {
        return channel;
    }
}