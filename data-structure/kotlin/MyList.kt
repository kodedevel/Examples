class MyList<E>(private var capacity: Int = INITIAL_CAPACITY) {
    var size: Int = 0
        private set

    val isEmpty: Boolean
        get() = size == 0

    private var elements: Array<E?>

    init {
        elements = arrayOfNulls<Any>(capacity) as Array<E?>
    }

    fun add(element: E?) {
        if (size == capacity) {

            val array = arrayOfNulls<Any>((2.let { capacity *= it; capacity })) as Array<E?>

            for (i in elements.indices) {
                array[i] = elements[i]
            }

            array[size++] = element
            elements = array
        } else {
            elements[size++] = element
        }
    }

    fun get(index: Int): E? {
        if (this.isEmpty) throw NoSuchElementException("The list is empty")

        if (index !in 0..<size) throw IndexOutOfBoundsException("index should be between 0 to " + (size - 1))

        return elements[index]
    }

    fun remove(index: Int): E? {
        if (this.isEmpty) throw NoSuchElementException("The list is empty")

        if (index !in 0..<size) throw IndexOutOfBoundsException("index should be between 0 to " + (size - 1))

        val removedElement = elements[index]
        elements[index] = null

        if (index < size - 1) {
            val array = arrayOfNulls<Any>(capacity) as Array<E?>
            var count = 0
            for (i in elements.indices) {
                if (elements[i] != null) array[count++] = elements[i]
            }

            elements = array
        }

        size--

        return removedElement
    }


    companion object {
        private const val INITIAL_CAPACITY = 3
    }

}