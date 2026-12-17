class MyHashSet<E> {
    private val map: MyHashMap<E?, Any?> = MyHashMap()

    val size: Int
        get() = map.size

    val isEmpty: Boolean
        get() = map.isEmpty

    fun add(e: E?): Boolean {
        if (map.containsKey(e)) return false

        map.put(e, null)

        return true
    }

    fun contains(e: E?): Boolean {
        return map.containsKey(e)
    }

    fun remove(e: E?): Boolean {
        if (!contains(e)) return false

        map.remove(e)

        return true
    }

    fun toArray(): Array<Any?> {
        val size: Int = map.size
        val elements = arrayOfNulls<Any>(size)

        val entries: Array<MyHashMap.Entry<E?, Any?>?> = map.toArray()

        for (i in entries.indices) {
            elements[i] = entries[i]?.key
        }

        return elements
    }

    override fun toString(): String {
        val sb = StringBuilder("[")

        val array = toArray()

        for (i in array.indices) {
            sb.append(array[i])
            if (i < array.size - 1) {
                sb.append(", ")
            }
        }

        sb.append("]")

        return sb.toString()
    }
}