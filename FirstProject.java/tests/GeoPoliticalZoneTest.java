import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GeoPoliticalZoneTest {

    @Test
    public void testNorthCentral() {
        assertEquals(GeoPoliticalZone.NORTH_CENTRAL,
                GeoPoliticalZone.getZone("Benue"));
    }

    @Test
    public void testNorthEast() {
        assertEquals(GeoPoliticalZone.NORTH_EAST,
                GeoPoliticalZone.getZone("Adamawa"));
    }

    @Test
    public void testNorthWest() {
        assertEquals(GeoPoliticalZone.NORTH_WEST,
                GeoPoliticalZone.getZone("Kano"));
    }

    @Test
    public void testSouthEast() {
        assertEquals(GeoPoliticalZone.SOUTH_EAST,
                GeoPoliticalZone.getZone("Anambra"));
    }

    @Test
    public void testSouthSouth() {
        assertEquals(GeoPoliticalZone.SOUTH_SOUTH,
                GeoPoliticalZone.getZone("Rivers"));
    }

    @Test
    public void testSouthWest() {
        assertEquals(GeoPoliticalZone.SOUTH_WEST,
                GeoPoliticalZone.getZone("Lagos"));
    }


    @Test
    public void testLowerCaseState() {
        assertEquals(GeoPoliticalZone.SOUTH_WEST,
                GeoPoliticalZone.getZone("lagos"));
    }
}