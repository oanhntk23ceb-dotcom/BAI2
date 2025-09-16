fun main() {
    val myList = listOf("apple", "banana", "cherry")

    // Duyệt bằng for-each
    for (element in myList) {
        println(element)
    }

    // Duyệt bằng while
    var index = 0
    while (index < myList.size) {
        println(myList[index])
        index++
    }
}
