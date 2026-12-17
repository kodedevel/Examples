import { MyLinkedList } from './MyLinkedList'

class MyQueue {
    constructor(elements = null) {
        this.list = new MyLinkedList();

        if (elements !== null) {
            for (let i = 0; i < elements.length; i++) {
                this.enqueue(elements[i]);
            }
        }
    }

    enqueue(e) {
        this.list.addLast(e);
    }

    dequeue() {
        if (this.isEmpty()) return null;
        return this.list.removeFirst();
    }

    peek() {
        if (this.isEmpty()) return null;
        return this.list.getFirst();
    }

    getSize() {
        return this.list.getSize();
    }

    isEmpty() {
        return this.list.isEmpty();
    }
}

export { MyQueue };