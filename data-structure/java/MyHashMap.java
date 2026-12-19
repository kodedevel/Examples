
public class MyHashMap<K, V> {

    private static final int DEFAULT_CAPACITY = 16;
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;

    private int capacity;
    private float loadFactor;

    private int size = 0;

    private MyLinkedList<Entry<K, V>>[] buckets;

    public MyHashMap(int capacity, float loadFactor) {
        if (loadFactor <= 0 || loadFactor > 1) {
            throw new IllegalArgumentException("load factor should be greater than 0 and less than or equal 1");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity can not be zero or less");
        }
        this.loadFactor = loadFactor;
        this.capacity = capacity;

        buckets = (MyLinkedList<Entry<K, V>>[]) new MyLinkedList[capacity];
    }

    public MyHashMap(int capacity) {
        this(capacity, DEFAULT_LOAD_FACTOR);
    }

    public MyHashMap() {
        this(DEFAULT_CAPACITY, DEFAULT_LOAD_FACTOR);
    }

    public int hash(K key) {
        if (key == null) {
            return -1;
        }

        int h = key.hashCode();
        h = h ^ (h >>> 16);

        return h & (capacity - 1);
    }

    public V get(K key) {

        int index = hash(key);
        MyLinkedList<Entry<K, V>> bucket = buckets[index];

        if (bucket != null) {

            for (int i = 0; i < bucket.getSize(); i++) {
                if (bucket.get(i).getKey().equals(key)) {
                    return bucket.get(i).value;
                }
            }
        }

        return null;
    }

    public boolean containsKey(K key) {

        int index = hash(key);
        MyLinkedList<Entry<K, V>> bucket = buckets[index];

        if (bucket == null) {
            return false;
        }

        for (int i = 0; i < bucket.getSize(); i++) {
            if (bucket.get(i).getKey().equals(key)) {
                return true;
            }
        }

        return false;
    }

    public V put(K key, V value) {

        int index = hash(key);

        if (index < 0) {
            return null;
        }

        if (size >= capacity * loadFactor) {
            resize();
        }

        MyLinkedList<Entry<K, V>> bucket = buckets[index];

        if (containsKey(key)) {

            for (int i = 0; i < bucket.getSize(); i++) {
                if (bucket.get(i).getKey().equals(key)) {
                    return bucket.get(i).setValue(value);
                }
            }

        } else {

            if (bucket == null) {
                buckets[index] = new MyLinkedList<>();
            }

            buckets[index].addLast(new Entry<>(key, value));

            size++;
        }

        return value;
    }

    public V remove(K key) {

        if (containsKey(key)) {

            int index = hash(key);
            MyLinkedList<Entry<K, V>> bucket = buckets[index];

            for (int i = 0; i < bucket.getSize(); i++) {
                if (bucket.get(i).getKey().equals(key)) {
                    size--;
                    return bucket.remove(i).getValue();
                }
            }

        }

        return null;
    }

    public Entry<K, V>[] toArray() {

        Entry<K, V>[] entries = (Entry<K, V>[]) new Entry[size];

        int index = 0;
        for (MyLinkedList<Entry<K, V>> list : buckets) {
            if (list != null) {

                for (int i = 0; i < list.getSize(); i++) {
                    if (list.get(i) != null) {
                        entries[index++] = list.get(i);
                    }
                }
            }
        }

        return entries;

    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void resize() {
        MyLinkedList<Entry<K, V>>[] oldBuckets = buckets;
        size = 0;
        capacity *= 2;
        buckets = (MyLinkedList<Entry<K, V>>[]) new MyLinkedList[capacity];

        for (MyLinkedList<Entry<K, V>> bucket : oldBuckets) {
            if (bucket != null) {
                for (int i = 0; i < bucket.getSize(); i++) {
                    put(bucket.get(i).getKey(), bucket.get(i).getValue());
                }
            }
        }
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("[ ");

        for (MyLinkedList<Entry<K, V>> bucket : buckets) {
            if (bucket != null) {
                for (int i = 0; i < bucket.getSize(); i++) {
                    sb.append(bucket.get(i)).append(" ");
                }
            }
        }

        sb.append(" ]");

        return sb.toString();
    }

    public static class Entry<K, V> {

        private final K key;
        private V value;

        public Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }

        public V setValue(V value) {
            V oldValue = this.value;
            this.value = value;
            return oldValue;
        }

        @Override
        public String toString() {
            return "{" + getKey() + " : " + getValue() + "}";
        }
    }
}
