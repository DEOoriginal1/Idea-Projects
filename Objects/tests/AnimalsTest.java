import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnimalsTest {


    @Test
    public void testAnimals() {
        Animals animals = new Dog();
        animals.breathe();
        animals.speak();
    }

    @Test
    public void testCat() {

    }

}