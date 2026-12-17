
public class MyQueue<E> {

    private final MyLinkedList<E> list = new MyLinkedList<>();

    public MyQueue(E[] elements) {
        for (int i = 0; i < elements.length; i++) {
            enqueue(elements[i]);
        }
    }

    public MyQueue() {

    }

    public void enqueue(E e) {
        list.addLast(e);
    }

    public E dequeue() {

        if (isEmpty()) {
            return null;
        }

        return list.removeFirst();
    }

    public E peek() {
        if (isEmpty()) {
            return null;
        }

        return list.getFirst();
    }

    public int getSize() {
        return list.getSize();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
}
