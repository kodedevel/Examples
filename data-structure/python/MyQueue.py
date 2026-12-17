import MyLinkedList

class MyQueue:

    def __init__(self, elements=None):
        self.list = MyLinkedList()
        
        if elements is not None:
            for i in range(len(elements)):
                self.enqueue(elements[i])

    def enqueue(self, e):
        self.list.add_last(e)

    def dequeue(self):
        if self.is_empty(): 
            return None
        return self.list.remove_first()

    def peek(self):
        if self.is_empty(): 
            return None
        return self.list.get_first()

    def get_size(self):
        return self.list._size

    def is_empty(self):
        return self.list.is_empty()