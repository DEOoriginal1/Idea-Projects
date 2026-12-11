public class Queue {

    private int numberOfElement;
    private String[] elements;

    public Queue(int queueSize){
        elements = new String[queueSize];
    }

    public boolean isEmpty(){
        return numberOfElement == 0;
    }

    public void enQueue(String element){
        if (numberOfElement == elements.length){
            throw new IllegalStateException("Queue Is Full My Boss");
        }
        elements[numberOfElement] = element;
        numberOfElement++;
    }

    public String deQueue(){
        if (isEmpty()){
            throw new IllegalStateException("Cannot Dequeue From An Empty Queue Boss");
        }
        String removedElement = elements[0];

        for (int index = 0; index < numberOfElement - 1; index++){
            elements[index] = elements[index + 1];
        }
        numberOfElement--;
        return removedElement;
    }

    public String peek(){
        if (isEmpty()){
            throw new IllegalStateException("You can't see what is not there Sir");
        }
        return elements[0];
    }

    public int size(){
        return numberOfElement;
    }
}