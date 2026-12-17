//MyLinkedList should be imported from MyLinkedList.kt

class MyStack<E>() {
    
    private val list: MyLinkedList<E> = MyLinkedList()

    val isEmpty: Boolean
        get() = list.size == 0
    
    val size: Int 
        get() = list.size
    
    constructor(elements: Array<E>): this() {
        for (i in elements.indices) {
            list.addLast(elements[i])
        }
    }

    fun pop(): E? {
        if (list.empty) return null
        return list.removeLast()
    }


    fun push(e: E) {
        list.addLast(e)
    }

    fun peek(): E? {
        if (list.empty) return null
        return list.getLast()
    }
    
}
        
