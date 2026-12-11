import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QueueTest{

    Queue myQueue;

    @BeforeEach
    public void setup(){
        myQueue = new Queue(5);
    }

    @Test
    public void testThatWhenAQueueIsCreated_QueueIsEmpty(){
        assertTrue(myQueue.isEmpty());
    }

    @Test
    public void testThatIfIAddAnElementIntoAnEmptyQueue_theSizeOfMyQueueIncreasesByOne(){
        myQueue.enQueue("David");
        assertEquals(1, myQueue.size());
    }

    @Test
    public void testThatIfIAddTwoElementsIntoAnEmptyQueue_theSizeOfMyQueueIncreasesToTwo(){
        myQueue.enQueue("David");
        myQueue.enQueue("Bolu");
        assertEquals(2, myQueue.size());
    }

    @Test
    public void testThatYouGetAnIllegalStateExceptionError_whenYouAddMoreElements_intoYourQueueWhenQueueIsFilled(){
        myQueue.enQueue("David");
        myQueue.enQueue("Emmanuel");
        myQueue.enQueue("Osekwe");
        myQueue.enQueue("DEO");
        myQueue.enQueue("ODE");

        try {
            myQueue.enQueue("Sam");

        } catch (IllegalStateException DEO){
            assertEquals("Queue Is Full My Boss", DEO.getMessage());
        }
    }

    @Test
    public void testThatYouGetAnIllegalStateExceptionError_whenYouRemoveElementFromYourQueueWhenQueueIsEmpty(){
        try {
            myQueue.deQueue();
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException DEO){
            assertEquals("Cannot Dequeue From An Empty Queue Boss", DEO.getMessage());
        }
    }

    @Test
    public void testThatYouCanRemoveAnElementFromMyQueue_theSizeOfMyQueueBecomesZero(){
        myQueue.enQueue("David");
        assertEquals(1,myQueue.size());


        myQueue.deQueue();
        assertEquals(0, myQueue.size());
    }

    @Test
    public void testThatYouCanAddDEOAndEmmanuelAndRemoveDEOAndEmmanuel_andSizeBecomesZero(){
        myQueue.enQueue("DEO");
        myQueue.enQueue("Emmanuel");

        assertEquals("DEO", myQueue.deQueue());
        assertEquals("Emmanuel", myQueue.deQueue());

        assertTrue(myQueue.isEmpty());
    }

    @Test
    public void testThatYouGetAnIllegalStateExceptionWhenYouPeekIntoAnEmptyQueue(){
        try {
            myQueue.peek();
            fail("Expected IllegalStateException was not thrown");

        } catch (IllegalStateException DEO){
            assertEquals("You can't see what is not there Sir", DEO.getMessage());
        }
    }

    @Test
    public void testThatTwoElementsAreAddedToMyQueueAnd_youPeekAtTheFirstElementAdded(){
        myQueue.enQueue("David");
        myQueue.enQueue("DEO");

        assertEquals("David", myQueue.peek());
    }

    @Test
    public void testThatYouAddFourElementsIntoTheQueueAndYou_canCheckTheSizeOfElementsInQueue(){
        myQueue.enQueue("David");
        myQueue.enQueue("Emmanuel");
        myQueue.enQueue("Osekwe");
        myQueue.enQueue("DEO");

        assertEquals(4, myQueue.size());
    }
}