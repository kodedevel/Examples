#MyLinkedList Should be imported from MyLinkedList.py
import MyLinkedList

class MyHashMap:
    DEFAULT_CAPACITY = 16
    DEFAULT_LOAD_FACTOR = 0.75

    # Nested Entry Class
    class Entry:
        def __init__(self, key, value):
            self.key = key
            self.value = value

        def get_key(self):
            return self.key

        def get_value(self):
            return self.value

        def set_value(self, value):
            oldValue = self.value
            self.value = value
            return oldValue

        def __str__(self):
            return "{" + str(self.get_key()) + " : " + str(self.get_value()) + "}"

    def __init__(self, capacity=DEFAULT_CAPACITY, load_factor=DEFAULT_LOAD_FACTOR):
        if load_factor <= 0 or load_factor > 1:
            raise ValueError("load factor should be greater than 0 and less than or equal 1")
        if capacity <= 0: 
            raise ValueError("Capacity can not be zero or less")
        
        self.load_factor = load_factor
        self.capacity = capacity
        self._size = 0

        self.buckets = [None] * capacity

    def hash(self, key):
        if key is None: return -1

        h = hash(key)
        h = h ^ (h >> 16)

        return h & (self.capacity - 1)

    def get(self, key):
        index = self.hash(key)
        bucket = self.buckets[index]

        if bucket is not None:
            for i in range(bucket._size):
                entry = bucket.get(i)
                if entry.get_key() == key:
                    return entry.get_value()

        return None

    def contains_key(self, key):
      
        index = self.hash(key)
        bucket = self.buckets[index]

        for i in range(bucket._size):
            if bucket.get(i).get_key() == key:
                return True
        return False

    def put(self, key, value):
        index = self.hash(key)

        if index < 0: return None

        if self._size >= self.capacity * self.load_factor: 
            self.resize()

        bucket = self.buckets[index]

        if self.contains_key(key):
            for i in range(bucket._size):
                entry = bucket.get(i)
                if entry.getKey() == key:
                    return entry.set_value(value)
        else:
            if self.buckets[index] is None: 
                self.buckets[index] = MyLinkedList()

            self.buckets[index].add_last(self.Entry(key, value))
            self._size += 1

        return value

    def remove(self, key):
        if self.contains_key(key):
            index = self.hash(key)
            bucket = self.buckets[index]

            for i in range(bucket._size):
                if bucket.get(i).get_key() == key:
                    self._size -= 1
                    return bucket.remove(i).get_value()

        return None

    def to_array(self):
        entries = [None] * self._size
        index = 0
        
        for list_obj in self.buckets:
            if list_obj is not None:
                for j in range(list_obj._size):
                    entry = list_obj.get(j)
                    if entry is not None:
                        entries[index] = entry
                        index += 1

        return entries

    def is_empty(self):
        return self._size == 0

    def resize(self):
        old_buckets = self.buckets
        self._size = 0
        self.capacity *= 2
        self.buckets = [None] * self.capacity

        for bucket in old_buckets:
            if bucket is not None:
                for j in range(bucket._size):
                    entry = bucket.get(j)
                    self.put(entry.get_key(), entry.get_value())

    def __str__(self):
        sb = "[ "
        for bucket in self.buckets:
            if bucket is not None:
                for j in range(bucket._size):
                    entry = bucket.get(j)
                    sb += str(entry) + " "
        sb += " ]"
        return sb