class MyLinkedList:
    class Node:
        def __init__(self, element, next_node=None, prev_node=None):
            self.element = element
            self.next = next_node
            self.prev = prev_node

    def __init__(self):
        self._first_node = None
        self._last_node = None
        self._size = 0

    def is_empty(self):
        return self._size == 0

    def get_size(self):
        return self._size

    def add_first(self, element):
        new_node = self.Node(element, None, None)

        if self.is_empty():
            self._first_node = new_node
            self._last_node = new_node
        else:
            self._first_node.prev = new_node
            new_node.next = self._first_node
            self._first_node = new_node

        self._size += 1

    def add_last(self, element):
        new_node = self.Node(element, None, None)

        if self.is_empty():
            self._first_node = new_node
            self._last_node = new_node
        else:
            self._last_node.next = new_node
            new_node.prev = self._last_node
            self._last_node = new_node

        self._size += 1

    def get_first(self):
        if self.is_empty():
            raise ValueError("The LinkedList is empty")
        return self._first_node.element

    def get_last(self):
        if self.is_empty():
            raise ValueError("The LinkedList is empty")
        return self._last_node.element

    def get(self, index):
        if index < 0 or index >= self._size:
            raise IndexError(f"The index should be between 0 and {self._size - 1}")
            
        if self._size == 1:
            node = self._first_node
        else:
            count = 0
            current_node = self._first_node
            while count != index:
                current_node = current_node.next
                count += 1
            node = current_node

        return node.element

    def remove_first(self):
        if self.is_empty():
            raise ValueError("The list is empty")

        removed_node = self._first_node
        if self._size == 1:
            self._first_node = None
            self._last_node = None
        else:
            self._first_node = self._first_node.next
            self._first_node.prev = None

        self._size -= 1
        return removed_node.element

    def add(self, index, element):
        if index < 0 or (index >= self._size and self._size != 0):
            raise IndexError("Index out of bounds")

        if index == 0:
            self.add_first(element)
        else:
            new_node = self.Node(element)
            count = 0
            current_node = self._first_node
            while count != index:
                current_node = current_node.next
                count += 1

            new_node.prev = current_node.prev
            current_node.prev.next = new_node
            new_node.next = current_node
            current_node.prev = new_node
            self._size += 1


    def remove_last(self):
        if self._size == 0:
            raise ValueError("List is empty")

        removed_node = self._last_node

        if self._size == 1:
            self._first_node = None
            self._last_node = None
        else:
            prev_node = self._last_node.prev
            prev_node.next = None
            self._last_node = prev_node

        self._size -= 1
        return removed_node.element


    def remove(self, index):
        # TODO Left as an exercise
        return None
        