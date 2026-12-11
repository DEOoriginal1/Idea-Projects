import java.util.Arrays;
public class Stack {

    private int numberOfElement;
    private String[] elements;

    public Stack(int stackSize){
        elements = new String[stackSize];
    }

    public boolean isEmpty(){
        return numberOfElement == 0;
    }

    public void push(String element){
        if (numberOfElement == elements.length){
            throw new IllegalStateException("Stack Is Full My Boss");
        }

        elements[numberOfElement] = element;
        numberOfElement++;
    }

    public String pop(){
        if (isEmpty()){
            throw new IllegalStateException("Cannot Pop From An Empty Stack Boss");
        }
        return elements[--numberOfElement];
    }

    public String peek(){
        if (isEmpty()){
            throw new IllegalStateException("You can't see what is not there Sir");
        }
        return elements[numberOfElement - 1];
    }

    public int size(){
        return numberOfElement;
    }
}

