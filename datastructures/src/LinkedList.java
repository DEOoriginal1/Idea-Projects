public class LinkedList {

    private Node firstNode;
    private int numberOfElements;

    public boolean isEmpty() {
        return numberOfElements == 0;
    }

    public void add(String element) {

        Node newNode = new Node(element);

        if (isEmpty()) {
            firstNode = newNode;
        } else {
            Node currentNode = firstNode;

            while (currentNode.next != null) {
                currentNode = currentNode.next;
            }

            currentNode.next = newNode;
        }

        numberOfElements++;
    }

    public String get(int index) {

        if (index < 0 || index >= numberOfElements) {
            throw new IllegalStateException("Index Doesn't Exist Boss");
        }

        Node currentNode = firstNode;

        for (int count = 0; count < index; count++) {
            currentNode = currentNode.next;
        }

        return currentNode.element;
    }

    public void remove(String element) {

        if (isEmpty()) {
            throw new IllegalStateException("LinkedList Is Empty My Boss");
        }

        if (firstNode.element.equals(element)) {
            firstNode = firstNode.next;
            numberOfElements--;
            return;
        }

        Node currentNode = firstNode;

        while (currentNode.next != null) {

            if (currentNode.next.element.equals(element)) {
                currentNode.next = currentNode.next.next;
                numberOfElements--;
                return;
            }

            currentNode = currentNode.next;
        }

        throw new IllegalStateException("Element Doesn't Exist Boss");
    }

    public boolean contains(String element) {

        Node currentNode = firstNode;

        while (currentNode != null) {

            if (currentNode.element.equals(element)) {
                return true;
            }

            currentNode = currentNode.next;
        }

        return false;
    }

    public int size() {
        return numberOfElements;
    }
}