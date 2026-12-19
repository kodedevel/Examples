class MyLinkedList<E> {

    private var firstNode: Node<E>? = null
    private var lastNode: Node<E>? = null
    var size = 0

    val  empty get() = size == 0

    fun addFirst(element: E){

        val newNode: Node<E> = Node(element)

        if (size == 0) {
            firstNode = newNode
            lastNode = newNode
        }else{
            newNode.next = firstNode
            firstNode!!.prev = newNode
            firstNode = newNode
        }

        size++
    }

    fun addLast(element: E){
        if (size == 0){
            firstNode = Node(element)
            lastNode = Node(element)
        }else{
            val node = Node(element)
            node.prev = lastNode
            lastNode!!.next = node
            lastNode = node
        }

        size++
    }

    fun getFirst(): E?{
        return firstNode?.element
    }


    fun getLast(): E?{
        return lastNode?.element
    }


    fun get(index: Int): E? {

        if (index !in 0..<size)
            throw IndexOutOfBoundsException("index should be between 0 to ${size - 1}")

        if (empty)
            throw NoSuchElementException("The List is empty")

        var node: Node<E>?

        var count = 0

        var currentNode = firstNode

        while (count != index ){
            currentNode = currentNode?.next
            count++
        }

        node = currentNode

        return node?.element
    }

    fun removeFirst(): E {

        if (empty)
            throw NoSuchElementException("There's no element in list")

        val node: Node<E>

        if (size == 1) {
            node = firstNode!!
            firstNode = null
            lastNode = null
        } else{
            node = firstNode!!
            firstNode = firstNode!!.next
            firstNode!!.prev = null
        }

        size--

        return node.element
    }

    fun add(index: Int, element: E){

        if (index < 0 || (index >= size &amp;&amp; size != 0)) throw IndexOutOfBoundsException()

        val newNode: Node<E> = Node(element)

        if (index == 0) {
            addFirst(element)
        } else {
            var count = 0
            var currentNode: Node<E>? = firstNode
            while (count != index) {
                currentNode = currentNode?.next
                count++
            }

            newNode.prev = currentNode?.prev
            currentNode?.prev?.next = newNode
            newNode.next = currentNode
            currentNode?.prev = newNode

            size++
        }

    }

    fun removeLast(): E?{

        if (size == 0) throw NoSuchElementException("List is empty")

        val removedNode: Node<E>? = lastNode

        if (size == 1) {
            firstNode = null
            lastNode = null
        } else {
            val prevNode: Node<E>? = lastNode!!.prev
            prevNode?.next = null
            lastNode = prevNode
        }

        size--

        return removedNode!!.element
    }

    fun remove(index: Int): E? {

        if (size == 0 || index >= size || index < 0) throw IllegalArgumentException("index is Zero or greater than or equals to size")

        var count = 0
        var currentNode = firstNode

        while (count != index){
            currentNode = currentNode?.next
            count++
        }

        currentNode?.next?.prev = currentNode.prev
        currentNode?.prev?.next = currentNode.next

        size--

        return currentNode?.element

    }

   private data class Node<E>(val element: E, var next: Node<E>? = null, var prev: Node<E>? = null)
}