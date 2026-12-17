import MyHashMap

class MyHashSet:

    def __init__(self):
        self.map = MyHashMap()

    def add(self, e):
        if self.map.contains_key(e): 
            return False

        self.map.put(e, None)
        return True

    def contains(self, e):
        return self.map.contains_key(e)

    def remove(self, e):
        if not self.contains(e): 
            return False

        self.map.remove(e)
        return True

    def get_size(self):
        return self.map._size

    def is_empty(self):
        return self.map.is_empty()

    def to_array(self):
        size = self.map._size
        elements = [None] * size

        entries = self.map.to_array()

        for i in range(len(entries)):
            elements[i] = entries[i].get_key()

        return elements

    def __str__(self):
        sb = "["
        array = self.toArray()

        for i in range(len(array)):
            sb += str(array[i])
            if i < len(array) - 1:
                sb += ", "

        sb += "]"
        return sb
        