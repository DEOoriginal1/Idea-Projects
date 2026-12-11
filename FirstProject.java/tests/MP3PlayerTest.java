import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MP3PlayerTest {

    @Test
    public void testToTurnOnMP3Player() {

        MP3Player player = new MP3Player();

        player.turnOn();

        assertTrue(player.isOn());
    }


    @Test
    public void testToTurnOffMP3Player() {

        MP3Player player = new MP3Player();
        player.turnOn();

        player.turnOff();

        assertFalse(player.isOn());
    }


    @Test
    public void testToAddSongToMp3Player() {

        MP3Player player = new MP3Player();
        player.turnOn();

        player.addSong("Made a Way");

        assertEquals(1, player.getSongCount());
        assertEquals("Made a Way", player.getCurrentSong());
    }

    @Test
    public void testToPlayMusicOnMyMP3Player() {

        MP3Player player = new MP3Player();
        player.turnOn();
        player.addSong("Made a Way");

        player.play();

        assertTrue(player.isPlaying());
    }


    @Test
    public void testToIncreaseVolumeOnMyMP3Player() {

        MP3Player player = new MP3Player();
        player.turnOn();
        player.addSong("Made a Way");
        player.play();

        int initialVolume = player.getVolume();

        player.increaseVolume();

        assertEquals(initialVolume + 1, player.getVolume());
    }

    @Test
    public void testToDecreaseVolumeOnMyMP3Player() {

        MP3Player player = new MP3Player();
        player.turnOn();
        player.addSong("Made a Way");
        player.play();

        player.increaseVolume();
        player.increaseVolume();

        int initialVolume = player.getVolume();

        player.decreaseVolume();

        assertEquals(initialVolume - 1, player.getVolume());
    }


    @Test
    public void testToChangeSongOnMyMP3Player() {

        MP3Player player = new MP3Player();
        player.turnOn();

        player.addSong("Made a Way");
        player.addSong("Intentional");

        player.play();

        player.changeSong("Intentional");

        assertEquals("Intentional", player.getCurrentSong());
    }


    @Test
    public void testToPlayNonExistingSongOnMyMP3Player() {

        MP3Player player = new MP3Player();
        player.turnOn();

        player.addSong("Made a Way");
        player.play();

        try {
            player.changeSong("Bigger Everyday");
            System.out.println("Song Playing!");;

        } catch (IllegalArgumentException DEO) {
            System.out.println(DEO.getMessage());
        }
    }
}