import { MyLinkedList } from './MyLinkedList'

class MyStack {
    constructor(elements = null) {
        this.list = new MyLinkedList();

        if (elements !== null) {
            for (let i = 0; i < elements.length; i++) {
                this.list.addLast(elements[i]);
            }
        }
    }

    pop() {
        if (this.list.isEmpty()) return null;
        return this.list.removeLast();
    }

    push(e) {
        this.list.addLast(e);
    }

    peek() {
        if (this.list.isEmpty()) return null;
        return this.list.getLast();
    }

    isEmpty() {
        return this.list.isEmpty();
    }

    getSize() {
        return this.list.getSize();
    }
}

export { MyStack };

