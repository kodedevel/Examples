
import java.util.NoSuchElementException;

public class MyLinkedList<E> {

    private Node<E> firstNode;
    private Node<E> lastNode;

    private int size;

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }

    public void addFirst(E element) {

        Node<E> newNode = new Node<>(element, null, null);

        if (isEmpty()) {
            firstNode = newNode;
            lastNode = newNode;
        } else {
            firstNode.prev = newNode;
            newNode.next = firstNode;
            firstNode = newNode;
        }

        size++;
    }

    public void addLast(E element) {
        Node<E> newNode = new Node<>(element, null, null);

        if (isEmpty()) {
            firstNode = newNode;
            lastNode = newNode;
        } else {
            lastNode.next = newNode;
            newNode.prev = lastNode;
            lastNode = newNode;
        }

        size++;
    }

    public E getFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("The LinkedList is empty");
        }

        return firstNode.element;
    }

    public E getLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("The LinkedList is empty");
        }

        return lastNode.element;
    }

    public E get(int index) {
        if (index < 0 || index > size - 1) {
            throw new IndexOutOfBoundsException("The index should be between 0 and " + (size - 1));
        }

        Node<E> node;

        if (size == 1) {
            node = firstNode;
        } else {
            int count = 0;
            Node<E> currentNode = firstNode;
            while (count != index) {
                currentNode = currentNode.next;
                count++;
            }

            node = currentNode;
        }

        return node.element;
    }

    public E removeFirst() {

        if (isEmpty()) {
            throw new NoSuchElementException("The list is empty");
        }

        Node<E> removedNode;

        if (size == 1) {
            removedNode = firstNode;
            firstNode = null;
            lastNode = null;
        } else {
            removedNode = firstNode;
            firstNode = firstNode.next;
            firstNode.prev = null;
        }

        size--;
        return removedNode.element;
    }

    public void add(int index, E element) {

        if (index < 0 || (index >= size && size != 0)) {
            throw new IndexOutOfBoundsException();
        }

        Node<E> newNode = new Node<>(element, null, null);

        if (index == 0) {
            addFirst(element);
        } else {
            int count = 0;
            Node<E> currentNode = firstNode;
            while (count != index) {
                currentNode = currentNode.next;
                count++;
            }

            newNode.prev = currentNode.prev;
            currentNode.prev.next = newNode;
            newNode.next = currentNode;
            currentNode.prev = newNode;

            size++;

        }

    }

    public E remove(int index) {
        //TODO Left as an exercise

        return null;
    }

    public E removeLast() {

        if (size == 0) {
            throw new NoSuchElementException("List is empty");
        }

        Node<E> removedNode = lastNode;

        if (size == 1) {
            firstNode = null;
            lastNode = null;
        } else {
            Node<E> prevNode = lastNode.prev;
            prevNode.next = null;
            lastNode = prevNode;
        }

        size--;

        return removedNode.element;
    }

    private static final class Node<E> {

        private final E element;
        private Node<E> next;
        private Node<E> prev;

        Node(E element, Node<E> next, Node<E> prev) {
            this.element = element;
            this.next = next;
            this.prev = prev;
        }

    }
}
