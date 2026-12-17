class MyList:
    INITIAL_CAPACITY = 3

    def __init__(self, capacity=INITIAL_CAPACITY):
        self.capacity = capacity
        self._size = 0
        self.elements = [None] * capacity

    def get_size(self):
        return self._size

    def add(self, element):
        if self._size == self.capacity:
            self.capacity *= 2
            new_array = [None] * self.capacity

            for i in range(len(self.elements)):
                new_array[i] = self.elements[i]

            new_array[self._size] = element
            self._size += 1
            self.elements = new_array
        else:
            self.elements[self._size] = element
            self._size += 1

    def get(self, index):
        if self.is_empty():
            raise ValueError("The list is empty")

        if index < 0 or index >= self._size:
            raise IndexError("index should be between 0 to " + str(self._size - 1))

        return self.elements[index]

    def remove(self, index):
        if self.is_empty():
            raise ValueError("The list is empty")

        if index < 0 or index >= self._size:
            raise IndexError("index should be between 0 to " + str(self._size - 1))

        removed_element = self.elements[index]
        self.elements[index] = None

        if index < self._size - 1:
            new_array = [None] * self.capacity
            count = 0
            for i in range(len(self.elements)):
                if self.elements[i] is not None:
                    new_array[count] = self.elements[i]
                    count += 1
            self.elements = new_array

        self._size -= 1
        return removed_element

    def is_empty(self):
        return self._size == 0