import java.util.Arrays;

public class ArrayList {

    private int numberOfElement;
    private String[] elements;

    public ArrayList(int arrayListSize) {
        elements = new String[arrayListSize];
    }


    public boolean isEmpty() {
        return numberOfElement == 0;
    }

    public void add(String element) {
        for (int index = 0; index < numberOfElement; index++) {
            if (numberOfElement == elements.length) {
                elements = Arrays.copyOf(elements, elements.length * 2);
            }
            elements[numberOfElement] = element;
            numberOfElement++;
        }
    }

    public int size(){
        return numberOfElement;
    }

}