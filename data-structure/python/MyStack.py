import MyLinkedList

class MyStack:

    def __init__(self, elements=None):
        self.list = MyLinkedList()

        if elements is not None:
            for i in range(len(elements)):
                self.list.add_last(elements[i])

    def pop(self):
        if self.list.isEmpty():
            return None
        return self.list.remove_last()

    def push(self, e):
        self.list.add_last(e)

    def peek(self):
        if self.list.is_empty():
            return None
        return self.list.get_last()

    def is_empty(self):
        return self.list.is_empty()

    def get_size(self):
        return self.list._size