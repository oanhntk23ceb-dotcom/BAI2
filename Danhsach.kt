fun main() {
    val numbers = listOf(1, 2, 3, 4, 5, 6)

    println("Kích thước list numbers: ${numbers.size}")
    println("Phần tử đầu tiên: ${numbers[0]}")

    val colors = listOf("red", "blue", "green").reversed()
    println("Danh sách màu sau khi đảo ngược: $colors")

    val entrees = mutableListOf<String>()
    entrees.add("spaghetti")
    println("Danh sách entrees sau khi thêm: $entrees")

    entrees[0] = "lasagna"
    println("Danh sách entrees sau khi sửa: $entrees")

    entrees.remove("lasagna")
    println("Danh sách entrees sau khi xóa: $entrees")
}
