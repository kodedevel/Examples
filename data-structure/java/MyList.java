
import java.util.NoSuchElementException;


public class MyList<E> {

    private static final int INITIAL_CAPACITY = 3;

    private int capacity;
    private int size;

    private E[] elements;

    public MyList(int capacity) {
        this.capacity = capacity;
        elements = (E[]) new Object[capacity];
    }

    public MyList() {
        this(INITIAL_CAPACITY);
    }

    public int getSize() {
        return size;
    }

    public void add(E element) {

        if (size == capacity) {

            E[] array = (E[]) new Object[(capacity *= 2)];

            for (int i = 0; i < elements.length; i++) {
                array[i] = elements[i];
            }

            array[size++] = element;
            elements = array;

        } else {
            elements[size++] = element;
        }
    }

    public E get(int index) {
        if (isEmpty()) {
            throw new NoSuchElementException("The list is empty");
        }

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index should be between 0 to " + (size - 1));
        }

        return elements[index];
    }

    public E remove(int index) {
        if (isEmpty()) {
            throw new NoSuchElementException("The list is empty");
        }

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index should be between 0 to " + (size - 1));
        }

        E removedElement = elements[index];
        elements[index] = null;

        if (index < size - 1) {
            E[] array = (E[]) new Object[capacity];
            int count = 0;
            for (int i = 0; i < elements.length; i++) {
                if (elements[i] != null) {
                    array[count++] = elements[i];
                }
            }

            elements = array;
        }

        size--;

        return removedElement;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
