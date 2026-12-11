import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayListTest {

    ArrayList myArrayList;

    @BeforeEach
    public void setUp(){
        myArrayList = new ArrayList(10);
    }

    @Test
    public void testThatWhenArrayListIsCreated_StackIsEmpty(){
        assertTrue(myArrayList.isEmpty());
    }

    @Test
    public void testThatIfIAddAnElementIntoAnEmptyArrayList_theSizeOfMyArrayListIncreasesByOne(){
        assertTrue(myArrayList.isEmpty());


        myArrayList.add("David");

        assertEquals(1, myArrayList.size());
    }

    @Test
    public void testThatIfIAddMoreElementsThatSpecifiedMyArrayListSizeStillAcceptsTheElements(){
        assertTrue(myArrayList.isEmpty());

        myArrayList.add("David");
        myArrayList.add("John");
        myArrayList.add("Peter");
        myArrayList.add("Mary");
        myArrayList.add("Jane");
        myArrayList.add("Paul");
        myArrayList.add("Mark");
        myArrayList.add("Luke");
        myArrayList.add("James");
        myArrayList.add("Simon");
        myArrayList.add("David");

        assertEquals(11, myArrayList.size());
    }


}