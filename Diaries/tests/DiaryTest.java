import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiaryTest {

    Diary diary;

    @BeforeEach
    public void setUp() {
        diary = new Diary("DEO", "8381");
    }

    @Test
    public void testThatDiaryIsLocked(){
        assertFalse(diary.isLocked());
    }

    @Test
    public void testThatDiaryCanBeUnlocked(){
        assertFalse(diary.isLocked());

        diary.unlockDiary("8381");

        assertTrue(diary.isLocked());
   }

    @Test
    public void testThatICanCreateAnEntry() {
        assertFalse(diary.isLocked());
        diary.unlockDiary("8381");

        diary.createEntry("My First Car", "I bought my first car");

        assertEquals(1, diary.numberOfEntries());
    }

    @Test
    public void testThatIcanCreateAsManyEntriesAsPossibleAndTheSizeOfTheEntriesIncreases(){
        assertFalse(diary.isLocked());
        diary.unlockDiary("8381");

        diary.createEntry("My First Car", "I bought my first car");
        diary.createEntry("My Second Car", "I bought my Second car");
        diary.createEntry("My Third Car", "I bought my third Car");
        diary.createEntry("My Fourth Car", "I bought my fourth car");

        assertEquals(4, diary.numberOfEntries());

    }

    @Test
    public void testThatYouCanfindAnEntryInTheListOfEntries() {
        assertFalse(diary.isLocked());
        diary.unlockDiary("8381");

        diary.createEntry("My First Car", "I bought my first car");
        assertEquals(1, diary.numberOfEntries());

        Entry entry = new Entry(1, "My first Car", "Cars are fun!!!");
        assertEquals("My first Car", entry.getTitle());
    }

    @Test
    public void testThatIfYouTryToFindAnEntryThatIsNotInTheListItWillReturnNull() {
        assertFalse(diary.isLocked());
        diary.unlockDiary("8381");

        diary.createEntry("My First Car", "I bought my first car");
        assertEquals(1, diary.numberOfEntries());

        assertEquals(null, diary.findEntryById(2));
    }


        @Test
        public void testThatYouCanDeleteAnEntryAndTheNumberOfEntriesReduces () {
            assertFalse(diary.isLocked());
            diary.unlockDiary("8381");


            diary.createEntry("My First Car", "I bought my first car");
            assertEquals(1, diary.numberOfEntries());

            diary.deleteEntry(1);
            assertEquals(0, diary.numberOfEntries());
        }



    @Test
    public void testThatYouGetAnIllegalArgumentExpressionErrorWhenYouWantToCreateEntryAndDiaryIsLocked(){
        assertFalse(diary.isLocked());
        diary.unlockDiary("8381");
        assertTrue(diary.isLocked());

        diary.lockDiary();

       assertThrows(IllegalArgumentException.class, () -> diary.createEntry("My First Car", "I bought my first car"));
    }

    @Test
    public void testThatYouGetAnIllegalArgumentExpressionErrorWhenYouWantToDeleteEntryAndDiaryIsLocked(){

        assertFalse(diary.isLocked());
        diary.unlockDiary("8381");
        assertTrue(diary.isLocked());

        diary.createEntry("My First Car", "I bought my first car");
        assertEquals(1, diary.numberOfEntries());

        diary.lockDiary();

       assertThrows(IllegalArgumentException.class, () ->  diary.deleteEntry(1));
    }



}