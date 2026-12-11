import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    Stack myStack;

    @BeforeEach
    public void setup(){
        myStack = new Stack(5);
    }

    @Test
    public void testThatWhenStackIsCreated_StackIsEmpty(){
        assertTrue(myStack.isEmpty());
    }

    @Test
    public void testThatIfIAddAnElementIntoAnEmptyQueue_theSizeOfMyQueueIncreasesByOne(){
        assertTrue(myStack.isEmpty());

        myStack.push("David");
        assertEquals("David", myStack.peek());

        myStack.pop();
        assertTrue(myStack.isEmpty());
    }

    @Test
    public void testThatIfIAddTwoElementsIntoAnEmptyStack_theSizeOfMyStackIncreasesToTwo(){
        myStack.push("David");
        myStack.push("Bolu");

        assertEquals(2, myStack.size());
    }

    @Test
    public void testThatYouGetAnIllegalStateExceptionError_whenYouAddMoreElements_intoYourStackWhenStackIsFilled(){
        myStack.push("David");
        myStack.push("Emmanuel");
        myStack.push("Osekwe");
        myStack.push("DEO");
        myStack.push("ODE");

        try {
            myStack.push("Sam");

        } catch (IllegalStateException DEO){
            assertEquals("Stack Is Full My Boss", DEO.getMessage());
        }
    }
    
    @Test
    public void testThatYouGetAnIllegalStateExceptionError_whenYouRemoveElementFromYourQueueWhenQueueIsEmpty(){
        try {
            myStack.pop();

        } catch (IllegalStateException DEO) {
            assertEquals("Cannot Pop From An Empty Stack Boss", DEO.getMessage());
        }

    }

    @Test
    public void testThatYouCanRemoveAnElementFromMyQueue_theSizeOfMyQueueBecomesZero(){
        myStack.push("David");
        assertEquals(1, myStack.size());
    }

    @Test
    public void testThatYouCanAddDEOAndEmmanuelAndRemoveDEOAndEmmanuel_andSizeBecomesZero(){
       assertEquals(0, myStack.size());

        myStack.push("DEO");
        myStack.push("Emmanuel");
        assertEquals(2, myStack.size());

        myStack.pop();
        myStack.pop();
        assertEquals(0, myStack.size());

    }


    @Test
    public void testThatYouCannotPeekIntoAnEmptyStack(){
        try {
            myStack.peek();

        } catch (IllegalStateException DEO) {
            assertEquals("You can't see what is not there Sir", DEO.getMessage());
        }
    }

    @Test
    public void testThatYouGetAnIllegalStateExceptionWhenYouPeekIntoAnEmptyStack(){
        myStack.push("David");
        myStack.push("DEO");
        assertEquals("DEO", myStack.peek());
    }

    @Test
    public void testThatYouAddFourElementsIntoTheSizeAndYou_canCheckTheSizeOfElementsInSize(){
        myStack.push("David");
        myStack.push("Emmanuel");
        myStack.push("Osekwe");
        myStack.push("DEO");
        assertEquals(4,myStack.size());
    }
}