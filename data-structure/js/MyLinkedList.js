class MyLinkedList {

    static Node = class {
        constructor(element, next = null, prev = null) {
            this.element = element;
            this.next = next;
            this.prev = prev;
        }
    }

    constructor() {
        this.firstNode = null;
        this.lastNode = null;
        this.size = 0;
    }

    isEmpty() {
        return this.size === 0;
    }

    getSize() {
        return this.size;
    }

    addFirst(element) {
        const newNode = new MyLinkedList.Node(element, null, null);

        if (this.isEmpty()) {
            this.firstNode = newNode;
            this.lastNode = newNode;
        } else {
            this.firstNode.prev = newNode;
            newNode.next = this.firstNode;
            this.firstNode = newNode;
        }

        this.size++;
    }

    addLast(element) {
        const newNode = new MyLinkedList.Node(element, null, null);

        if (this.isEmpty()) {
            this.firstNode = newNode;
            this.lastNode = newNode;
        } else {
            this.lastNode.next = newNode;
            newNode.prev = this.lastNode;
            this.lastNode = newNode;
        }

        this.size++;
    }

    getFirst() {
        if (this.isEmpty()) throw new Error("The LinkedList is empty");
        return this.firstNode.element;
    }

    getLast() {
        if (this.isEmpty()) throw new Error("The LinkedList is empty");
        return this.lastNode.element;
    }

    get(index) {
        if (index < 0 || index >= this.size) {
            throw new RangeError(`The index should be between 0 and ${this.size - 1}`);
        }

        let node;
        if (this.size === 1) {
            node = this.firstNode;
        } else {
            let count = 0;
            let currentNode = this.firstNode;
            while (count !== index) {
                currentNode = currentNode.next;
                count++;
            }
            node = currentNode;
        }

        return node.element;
    }

    removeFirst() {
        if (this.isEmpty()) throw new Error("The list is empty");

        let removedNode;

        if (this.size === 1) {
            removedNode = this.firstNode;
            this.firstNode = null;
            this.lastNode = null;
        } else {
            removedNode = this.firstNode;
            this.firstNode = this.firstNode.next;
            this.firstNode.prev = null;
        }

        this.size--;
        return removedNode.element;
    }

    add(index, element) {
        if (index < 0 || (index >= this.size && this.size !== 0)) {
            throw new RangeError("Index out of bounds");
        }

        if (index === 0) {
            this.addFirst(element);
        } else {
            const newNode = new MyLinkedList.Node(element);
            let count = 0;
            let currentNode = this.firstNode;
            while (count !== index) {
                currentNode = currentNode.next;
                count++;
            }

            newNode.prev = currentNode.prev;
            currentNode.prev.next = newNode;
            newNode.next = currentNode;
            currentNode.prev = newNode;
            this.size++;
        }
    }


    removeLast() {
        if (this.size === 0) throw new Error("List is empty");

        let removedNode = this.lastNode;

        if (this.size === 1) {
            this.firstNode = null;
            this.lastNode = null;
        } else {
            let prevNode = this.lastNode.prev;
            prevNode.next = null;
            this.lastNode = prevNode;
        }

        this.size--;
        return removedNode.element;
    }

    remove(index) {
        // TODO Left as an exercise
        return null;
    }
}

export { MyLinkedList }