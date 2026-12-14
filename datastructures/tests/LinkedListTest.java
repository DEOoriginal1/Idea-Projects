import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {

    LinkedList myLinkedList;

    @BeforeEach
    public void setup() {
        myLinkedList = new LinkedList();
    }

    @Test
    public void testThatLinkedListIsEmpty() {
        assertTrue(myLinkedList.isEmpty());
    }

    @Test
    public void testThatICanAddElementToLinkedList() {
        myLinkedList.add("David");

        assertEquals(1, myLinkedList.size());
    }

    @Test
    public void testThatICanAddTwoElementsToLinkedList() {
        myLinkedList.add("David");
        myLinkedList.add("DEO");

        assertEquals(2, myLinkedList.size());
    }

    @Test
    public void testThatICanGetElementFromLinkedList() {
        myLinkedList.add("David");

        assertEquals("David", myLinkedList.get(0));
    }

    @Test
    public void testThatICanGetTwoElementsFromLinkedList() {
        myLinkedList.add("David");
        myLinkedList.add("DEO");

        assertEquals("David", myLinkedList.get(0));
        assertEquals("DEO", myLinkedList.get(1));
    }

    @Test
    public void testThatYouCannotGetElementFromUnknownIndex() {
        try {
            myLinkedList.get(0);
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException DEO) {
            assertEquals("Index Doesn't Exist Boss", DEO.getMessage());
        }
    }

    @Test
    public void testThatICanRemoveElementFromLinkedList() {
        myLinkedList.add("David");

        myLinkedList.remove("David");

        assertEquals(0, myLinkedList.size());
    }

    @Test
    public void testThatLinkedListBecomesEmptyAfterRemovingAllElements() {
        myLinkedList.add("David");
        myLinkedList.add("DEO");

        myLinkedList.remove("David");
        myLinkedList.remove("DEO");

        assertTrue(myLinkedList.isEmpty());
    }

    @Test
    public void testThatICanCheckIfLinkedListContainsElement() {
        myLinkedList.add("David");

        assertTrue(myLinkedList.contains("David"));
    }

    @Test
    public void testThatLinkedListDoesNotContainUnknownElement() {
        assertFalse(myLinkedList.contains("David"));
    }

    @Test
    public void testThatYouCannotRemoveUnknownElement() {
        try {
            myLinkedList.remove("David");
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException DEO) {
            assertEquals("LinkedList Is Empty My Boss", DEO.getMessage());
        }
    }
}