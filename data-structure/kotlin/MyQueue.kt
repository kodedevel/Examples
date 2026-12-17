//My MyLinkedList Should be imported from MyLinkedList.kt

class MyQueue<E>() {
    private val list: MyLinkedList<E> = MyLinkedList()
    
    val size: Int
        get() = list.size

    val empty: Boolean
        get() = list.empty

    constructor(elements: Array<E>): this(){
        for (i in elements.indices)
            enqueue(elements[i])
    }

    fun enqueue(e: E) {
        list.addLast(e)
    }

    fun dequeue(): E? {

       if(empty) return null

       return list.removeFirst()
    }

    fun peek(): E? {
        if(empty) return null
        return list.getFirst()
    }
}