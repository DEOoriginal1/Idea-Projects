import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SetTest{

    Set mySet;

    @BeforeEach
    public void setUp(){
        mySet = new Set(5);
    }

    @Test
    public void testThatWhenSetIsCreated_SetIsEmpty(){
        assertTrue(mySet.isEmpty());
    }

    @Test
    public void testThatIfIAddAnElementIntoAnEmptyQueue_theSizeOfMyQueueIncreasesByOne(){
        assertTrue(mySet.isEmpty());

        mySet.add("David");

        assertEquals(1, mySet.size());
    }

    @Test
    public void testThatIfIAddTwoElementsIntoAnEmptyStack_theSizeOfMyStackIncreasesToTwo(){
        assertTrue(mySet.isEmpty());

        mySet.add("David");
        mySet.add("Bolu");

        assertEquals(2, mySet.size());
    }

    @Test
    public void testThatICanAddTwoSimilarElementsIntoAnEmptySet_andSizeStillRemainsOne(){
        assertTrue(mySet.isEmpty());

        mySet.add("David");
        mySet.add("David");

        assertEquals(1, mySet.size());
    }


    @Test
    public void testThatYouGetAnIllegalStateExceptionError_whenYouRemoveElementFromYourSetWhenSetIsEmpty(){
        try {
            mySet.remove("David");

        } catch (IllegalStateException DEO){
            assertEquals("Cannot remove From An Empty Set Boss", DEO.getMessage());
        }
    }

    @Test
    public void testThatYouCanRemoveAnElementFromMySet_theSizeOfMySetBecomesZero(){
        mySet.add("David");
        assertEquals(1, mySet.size());

        mySet.remove("David");
        assertTrue(mySet.isEmpty());
    }

    @Test
    public void testThatYouCanAddDEOAndEmmanuelAndRemoveDEOAndEmmanuel_andSizeBecomesZero(){
        assertTrue(mySet.isEmpty());

        mySet.add("DEO");
        mySet.add("Emmanuel");
        assertEquals(2, mySet.size());

        mySet.remove("DEO");
        mySet.remove("Emmanuel");
        assertTrue(mySet.isEmpty());
    }

    @Test
    public void testThatYouAddFourElementsIntoTheSetAndYou_canCheckTheSizeOfElementsInSize(){
        mySet.add("David");
        mySet.add("Emmanuel");
        mySet.add("Osekwe");
        mySet.add("DEO");

        assertEquals(4, mySet.size());
    }


}
