//MyLinkedList Should be imported from MyLinkedList.java

public class MyStack<E> {

    private final MyLinkedList<E> list = new MyLinkedList<>();

    public MyStack(E[] elements) {
        for (int i = 0; i < elements.length; i++) {
            list.addLast(elements[i]);
        }
    }

    public MyStack() {

    }

    public E pop() {
        if (list.isEmpty()) {
            return null;
        }
        return list.removeLast();
    }

    public void push(E e) {
        list.addLast(e);
    }

    public E peek() {
        if (list.isEmpty()) {
            return null;
        }
        return list.getLast();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int getSize() {
        return list.getSize();
    }
}
