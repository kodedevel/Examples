
public class MyHashSet<E> {

    private final MyHashMap<E, Object> map = new MyHashMap<>();

    public boolean add(E e) {

        if (map.containsKey(e)) {
            return false;
        }

        map.put(e, null);

        return true;
    }

    public boolean contains(E e) {
        return map.containsKey(e);
    }

    public boolean remove(E e) {

        if (!contains(e)) {
            return false;
        }

        map.remove(e);

        return true;
    }

    public int getSize() {
        return map.getSize();
    }

    public boolean isEmpty() {
        return map.isEmpty();
    }

    public Object[] toArray() {

        int size = map.getSize();
        Object[] elements = new Object[size];

        MyHashMap.Entry<E, Object>[] entries = map.toArray();

        for (int i = 0; i < entries.length; i++) {
            elements[i] = entries[i].getKey();
        }

        return elements;
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder("[");

        Object[] array = toArray();

        for (int i = 0; i < array.length; i++) {
            sb.append(array[i]);
            if (i < array.length - 1) {
                sb.append(", ");

            }
        }

        sb.append("]");

        return sb.toString();
    }
}
