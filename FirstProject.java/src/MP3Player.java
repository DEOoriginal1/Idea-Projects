import java.util.ArrayList;

public class MP3Player {

    
    private boolean isOn;
    private ArrayList<String> songs;
    private int currentSong;
    private boolean isPlaying;
    private int volume;

    
    public MP3Player() {

        isOn = false;
        songs = new ArrayList<>();
        currentSong = -1;
        isPlaying = false;
        volume = 10;
    }

    
    public void turnOn() {
        isOn = true;
    }

    
    public void turnOff() {
        isOn = false;
        isPlaying = false;
    }

    
    public boolean isOn() {
        return isOn;
    }

    
    public void addSong(String song) {

        if (!isOn) {
            throw new IllegalStateException("MP3 Player is OFF");
        }

        if (song == null || song.isEmpty()) {
            throw new IllegalArgumentException("Invalid song name Boss!");
        }

        songs.add(song);

        if (currentSong == -1) {
            currentSong = 0;
        }
    }

    
    public void play() {

        if (!isOn) {
            throw new IllegalStateException("MP3 Player is OFF");
        }

        if (songs.isEmpty()) {
            throw new IllegalStateException("No songs available Boss!");
        }

        if (currentSong == -1) {
            throw new IllegalStateException("No song selected Boss!");
        }

        isPlaying = true;
    }

    
    public void increaseVolume() {

        if (!isOn || !isPlaying) {
            throw new IllegalStateException("MP3 Player must be ON and playing");
        }

        if (volume < 100) {
            volume++;
        }
    }

    
    public void decreaseVolume() {

        if (!isOn || !isPlaying) {
            throw new IllegalStateException("MP3 Player must be ON and playing");
        }

        if (volume > 0) {
            volume--;
        }
    }

    
    public void changeSong(String song) {

        if (!isOn || !isPlaying) {
            throw new IllegalStateException("MP3 Player must be ON and playing");
        }

        int songIndex = songs.indexOf(song);

        if (songIndex == -1) {
            throw new IllegalArgumentException("Song does not exist Boss!");
        }

        currentSong = songIndex;
    }

    
    public boolean isPlaying() {
        return isPlaying;
    }

    
    public int getVolume() {
        return volume;
    }

    
    public String getCurrentSong() {

        if (currentSong == -1) {
            return null;
        }

        return songs.get(currentSong);
    }


    public int getSongCount() {
        return songs.size();
    }
}