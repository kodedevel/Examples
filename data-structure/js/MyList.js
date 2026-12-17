class MyList {
    // Static constant for initial capacity
    static INITIAL_CAPACITY = 3;

    constructor(capacity = MyList.INITIAL_CAPACITY) {
        this.capacity = capacity;
        this.size = 0;
        this.elements = new Array(capacity).fill(null);
    }

    getSize() {
        return this.size;
    }

    add(element) {
        if (this.size === this.capacity) {
            this.capacity *= 2;
            const newArray = new Array(this.capacity).fill(null);

            for (let i = 0; i < this.elements.length; i++) {
                newArray[i] = this.elements[i];
            }

            newArray[this.size++] = element;
            this.elements = newArray;
        } else {
            this.elements[this.size++] = element;
        }
    }

    get(index) {
        if (this.isEmpty()) {
            throw new Error("The list is empty"); // Approximate for NoSuchElementException
        }

        if (index < 0 || index >= this.size) {
            throw new RangeError("index should be between 0 to " + (this.size - 1));
        }

        return this.elements[index];
    }

    remove(index) {
        if (this.isEmpty()) {
            throw new Error("The list is empty");
        }

        if (index < 0 || index >= this.size) {
            throw new RangeError("index should be between 0 to " + (this.size - 1));
        }

        const removedElement = this.elements[index];
        this.elements[index] = null;

        if (index < this.size - 1) {
            const newArray = new Array(this.capacity).fill(null);
            let count = 0;
            for (let i = 0; i < this.elements.length; i++) {
                if (this.elements[i] !== null) {
                    newArray[count++] = this.elements[i];
                }
            }
            this.elements = newArray;
        }

        this.size--;
        return removedElement;
    }

    isEmpty() {
        return this.size === 0;
    }
}

export { MyList };