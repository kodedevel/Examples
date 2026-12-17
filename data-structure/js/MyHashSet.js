import { MyHashMap } from "./MyHashMap";

class MyHashSet {
    constructor() {
        this.map = new MyHashMap();
    }

    add(e) {
        if (this.map.containsKey(e)) return false;

        this.map.put(e, null);
        return true;
    }

    contains(e) {
        return this.map.containsKey(e);
    }

    remove(e) {
        if (!this.contains(e)) return false;

        this.map.remove(e);
        return true;
    }

    getSize() {
        return this.map.getSize();
    }

    isEmpty() {
        return this.map.isEmpty();
    }

    toArray() {
        const size = this.map.getSize();
        const elements = new Array(size);

        const entries = this.map.toArray();

        for (let i = 0; i < entries.length; i++) {
            elements[i] = entries[i].getKey();
        }

        return elements;
    }

    toString() {
        let sb = "[";
        const array = this.toArray();

        for (let i = 0; i < array.length; i++) {
            sb += array[i];
            if (i < array.length - 1) {
                sb += ", ";
            }
        }

        sb += "]";
        return sb;
    }
}

export { MyHashSet };