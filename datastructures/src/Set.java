import java.util.Arrays;

public class Set{

    private int numberOfElement;
    private String[] elements;

    public Set(int setSize){
        elements = new String[setSize];
    }

    public boolean isEmpty(){
        return numberOfElement == 0;
    }

    public boolean contains(String element){
        for (int index = 0; index < numberOfElement; index++){
            if (elements[index].equals(element)){
                return true;
            }
        }
        return false;
    }

    public void add(String element) {
        if (contains(element)) {

        } else {
            for (int index = 0; index < numberOfElement; index++) {
                if (numberOfElement == elements.length) {
                    elements = Arrays.copyOf(elements, elements.length * 2);
                }
                elements[numberOfElement++] = element;
            }
        }
    }

    public void remove(String element){
        if (isEmpty()){
            throw new IllegalStateException("Cannot remove From An Empty Set Boss");
        }

        for (int index = 0; index < numberOfElement; index++){

            if (elements[index].equals(element)){
                elements[index] = elements[numberOfElement - 1];
                numberOfElement--;
                return;
            }
        }
    }


    public int size(){
        return numberOfElement;
    }
}