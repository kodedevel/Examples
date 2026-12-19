class MyHashMap<K, V> (var capacity: Int = DEFAULT_CAPACITY,val loadFactor: Float = DEFAULT_LOAD_FACTOR) {

    var size: Int = 0
        private set

    private var buckets: Array<MyLinkedList<Entry<K?, V?>>?>

    init {
        require(!(loadFactor <= 0 || loadFactor > 1)) { "load factor should be greater than 0 and less than or equal 1" }
        require(capacity > 0) { "Capacity can not be zero or less" }

        buckets = arrayOfNulls(capacity)
    }

    fun hash(key: K?): Int {
        if (key == null) return -1

        var h = key.hashCode()
        h = h xor (h ushr  16)

        return h and (capacity - 1)
    }

    fun get(key: K?): V? {
        val index = hash(key)
        val bucket: MyLinkedList<Entry<K?, V?>>? = buckets[index]

        if (bucket != null) {
            for(i in 0 until bucket.size) {
                val entry = bucket.get(i)
                if (entry?.key == key) return entry?.value;
            }
        }

        return null
    }

    fun containsKey(key: K?): Boolean {
        val index = hash(key)
        val bucket: MyLinkedList<Entry<K?, V?>>? = buckets[index]

        if (bucket != null) {
            for (i in 0 until bucket.size){
                val entry = bucket.get(i)
                if (entry?.key == key) return true
            }
        }

        return false
    }

    fun put(key: K?, value: V?): V? {
        val index = hash(key)

        if (index < 0) return null

        if (size >= capacity * loadFactor) resize()

        val bucket: MyLinkedList<Entry<K?, V?>>? = buckets[index]

        if (containsKey(key)) {

            for (i in 0 until bucket!!.size){
                val entry = bucket.get(i)
                if (entry?.key == key) return entry?.setValue(value)
            }

        } else {

            if (bucket == null) buckets[index] = MyLinkedList()

            buckets[index]?.addLast(Entry(key, value))

            size++
        }

        return value
    }

    fun remove(key: K?): V? {
        if (containsKey(key)) {
            val index = hash(key)
            val bucket: MyLinkedList<Entry<K?, V?>>? = buckets[index]

            if(bucket != null)
            for (i in 0 until  bucket.size) {
                val entry = bucket.get(i)
                if (entry?.key == key) return bucket.remove(i)?.value
            }

            size--
        }

        return null
    }

    fun toArray(): Array<Entry<K?, V?>?> {

        val entries: Array<Entry<K?, V?>?> = arrayOfNulls(size)

        var index = 0
        for (list in buckets) {
            if (list != null) {
                for (i in 0 until list.size){
                    entries[index++] = list.get(i)
                }
            }
        }

        return entries
    }

    private fun resize() {
        val oldBuckets = buckets
        size = 0
        capacity *= 2
        buckets = arrayOfNulls(capacity)

        for (bucket in oldBuckets) {
            if (bucket != null) {
                for (i in 0 until bucket.size){
                    val entry = bucket.get(i)
                    put(entry?.key, entry?.value)
                }
            }
        }
    }

    override fun toString(): String {
        val sb = StringBuilder()

        sb.append("[ ")

        for (bucket in buckets) {
            if (bucket != null) {
                for (i in 0 until bucket.size){
                    val entry = bucket.get(i)
                    sb.append(entry).append(" ")
                }
            }
        }

        sb.append(" ]")

        return sb.toString()
    }

    data class Entry<K, V>(val key: K?, var value: V?) {
        fun setValue(value: V): V? {
            val oldValue = this.value
            this.value = value
            return oldValue
        }

        override fun toString(): String {
            return "{" + this.key + " : " + this.value + "}"
        }
    }

    companion object {
        private const val DEFAULT_CAPACITY = 16
        private const val DEFAULT_LOAD_FACTOR = 0.75f
    }
}