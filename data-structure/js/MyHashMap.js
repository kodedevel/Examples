//MyLinkedList Should be imported from MyLinkedList.js

class MyHashMap {
    static DEFAULT_CAPACITY = 16;
    static DEFAULT_LOAD_FACTOR = 0.75;

    // Nested Entry Class
    static Entry = class {
        constructor(key, value) {
            this.key = key;
            this.value = value;
        }

        getKey() {
            return this.key;
        }

        getValue() {
            return this.value;
        }

        setValue(value) {
            const oldValue = this.value;
            this.value = value;
            return oldValue;
        }

        toString() {
            return "{" + this.getKey() + " : " + this.getValue() + "}";
        }
    };

    constructor(capacity = MyHashMap.DEFAULT_CAPACITY, loadFactor = MyHashMap.DEFAULT_LOAD_FACTOR) {
        if (loadFactor <= 0 || loadFactor > 1)
            throw new Error("load factor should be greater than 0 and less than or equal 1");
        if (capacity <= 0) throw new Error("Capacity can not be zero or less");

        this.loadFactor = loadFactor;
        this.capacity = capacity;
        this.size = 0;

        this.buckets = new Array(capacity).fill(null);
    }

    hash(key) {
        if (key === null || key === undefined) return -1;

        // Custom simple hash code generator to mimic Java's .hashCode()
        let h = 0;
        const s = String(key);
        for (let i = 0; i < s.length; i++) {
            h = (31 * h + s.charCodeAt(i)) | 0;
        }

        h = h ^ (h >>> 16);
        return h & amp; (this.capacity - 1);
    }

    get(key) {
        const index = this.hash(key);
        const bucket = this.buckets[index];

        if (bucket !== null) {
            // Using getSize() from our custom MyLinkedList implementation
            for (let i = 0; i < bucket.getSize(); i++) {
                const entry = bucket.get(i);
                if (entry.getKey() === key)
                    return entry.getValue();
            }
        }

        return null;
    }

    containsKey(key) {
        const index = this.hash(key);
        const bucket = this.buckets[index];

        for (let i = 0; i < bucket.getSize(); i++) {
            if (bucket.get(i).getKey() === key) {
                return true;
            }
        }
        return false;
    }

    put(key, value) {
        const index = this.hash(key);

        if (index < 0) return null;

        if (this.size >= this.capacity * this.loadFactor) this.resize();

        const bucket = this.buckets[index];

        if (this.containsKey(key)) {
            for (let i = 0; i < bucket.getSize(); i++) {
                const entry = bucket.get(i);
                if (entry.getKey() === key) {
                    return entry.setValue(value);
                }
            }
        } else {
            if (this.buckets[index] === null) this.buckets[index] = new MyLinkedList();

            this.buckets[index].addLast(new MyHashMap.Entry(key, value));
            this.size++;
        }

        return value;
    }

    remove(key) {
        if (this.containsKey(key)) {
            const index = this.hash(key);
            const bucket = this.buckets[index];

            for (let i = 0; i < bucket.getSize(); i++) {
                if (bucket.get(i).getKey() === key) {
                    this.size--;
                    return bucket.remove(i).getValue();
                }
            }
        }

        return null;
    }

    toArray() {
        const entries = new Array(this.size);
        let index = 0;

        for (let i = 0; i < this.buckets.length; i++) {
            const list = this.buckets[i];
            if (list !== null) {
                for (let j = 0; j < list.getSize(); j++) {
                    const entry = list.get(j);
                    if (entry !== null) {
                        entries[index++] = entry;
                    }
                }
            }
        }

        return entries;
    }

    getSize() {
        return this.size;
    }

    isEmpty() {
        return this.size === 0;
    }

    resize() {
        const oldBuckets = this.buckets;
        this.size = 0;
        this.capacity *= 2;
        this.buckets = new Array(this.capacity).fill(null);

        for (let i = 0; i < oldBuckets.length; i++) {
            const bucket = oldBuckets[i];
            if (bucket !== null) {
                for (let j = 0; j < bucket.getSize(); j++) {
                    const entry = bucket.get(j);
                    this.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }

    toString() {
        let sb = "[ ";
        for (let i = 0; i < this.buckets.length; i++) {
            const bucket = this.buckets[i];
            if (bucket !== null) {
                for (let j = 0; j < bucket.getSize(); j++) {
                    const entry = bucket.get(j);
                    sb += entry.toString() + " ";
                }
            }
        }
        sb += " ]";
        return sb;
    }
}

export { MyHashMap };