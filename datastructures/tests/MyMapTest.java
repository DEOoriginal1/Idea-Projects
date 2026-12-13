import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class MyMapTest {
    MyMap<String, Integer> map;

    @BeforeEach
    public void setUp() {
        map = new MyMap<>();
    }


    @Test
    public void testThatMapIsEmpty_WhenANewMapIsCreated() {
        assertTrue(map.isEmpty());
    }

    @Test
    public void testThatMapIsNotEmpty_WhenAnEntryIsAdded() {
        map.put("DEO", 22);
        assertFalse(map.isEmpty());
    }

    @Test
    public void testThatMapSizeIncreases_WhenAnEntryIsAdded() {
        map.put("DEO", 22);
        assertEquals(1, map.size());
    }

    @Test
    public void testThatMapSizeIncreases_WhenMultipleEntriesAreAdded() {
        map.put("DEO", 22);
        map.put("Emmanuel", 20);
        map.put("David", 25);
        assertEquals(3, map.size());
    }

    @Test
    public void testThatMapReturnsTheCorrectValue_WhenAnExistingKeyIsRetrieved() {
        map.put("DEO", 22);
        assertEquals(22, map.get("DEO"));
    }

    @Test
    public void testThatMapReturnsNull_WhenANonExistingKeyIsRetrieved() {
        assertNull(map.get("DEO"));
    }

    @Test
    public void testThatMapUpdatesTheValue_WhenAnExistingKeyIsAddedAgain() {
        map.put("DEO", 22);
        map.put("DEO", 25);
        assertEquals(25, map.get("DEO"));
    }

    @Test
    public void testThatMapSizeDoesNotIncrease_WhenAnExistingKeyIsAddedAgain() {
        map.put("DEO", 22);
        map.put("DEO", 25);
        assertEquals(1, map.size());
    }

    @Test
    public void testThatMapContainsAKey_WhenTheKeyExists() {
        map.put("DEO", 20);
        assertTrue(map.containsKey("DEO"));
    }

    @Test
    public void testThatMapDoesNotContainAKey_WhenTheKeyDoesNotExist() {
        assertFalse(map.containsKey("DEO"));
    }

    @Test
    public void testThatMapSizeDecreases_WhenAnExistingKeyIsRemoved() {
        map.put("DEO", 20);
        map.put("Emmanuel", 25);
        map.remove("DEO");
        assertEquals(1, map.size());
    }

    @Test
    public void testThatMapReturnsTheRemovedValue_WhenAnExistingKeyIsRemoved() {
        map.put("DEO", 20);
        assertEquals(20, map.remove("DEO"));
    }

    @Test
    public void testThatMapSizeRemainsUnchanged_WhenANonExistingKeyIsRemoved() {
        map.put("DEO", 20);
        assertNull(map.remove("Emmanuel"));
        assertEquals(1, map.size());
    }

    @Test
    public void testThatMapIsEmpty_WhenAllEntriesAreCleared() {
        map.put("DEO", 22);
        map.put("Emmanuel", 20);
        map.clear();
        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
    }
}