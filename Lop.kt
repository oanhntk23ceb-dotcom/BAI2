// Lớp trừu tượng chung cho các loại nhà
abstract class Dwelling(val residents: Int) {
    abstract val buildingMaterial: String
    abstract fun floorArea(): Double
}

// Nhà tròn
open class RoundHut(residents: Int, val radius: Double) : Dwelling(residents) {
    override val buildingMaterial = "Straw"
    override fun floorArea(): Double {
        return Math.PI * radius * radius
    }
}

// Nhà tròn nhiều tầng
class RoundTower(residents: Int, radius: Double, val floors: Int) : RoundHut(residents, radius) {
    override val buildingMaterial = "Stone"
    override fun floorArea(): Double {
        return super.floorArea() * floors
    }
}

// Nhà vuông
class SquareCabin(residents: Int, val length: Double) : Dwelling(residents) {
    override val buildingMaterial = "Wood"
    override fun floorArea(): Double {
        return length * length
    }
}

fun main() {
    val cabin = SquareCabin(4, 10.0)
    println("Square Cabin: ${cabin.floorArea()} m², Material: ${cabin.buildingMaterial}")

    val hut = RoundHut(3, 5.0)
    println("Round Hut: ${hut.floorArea()} m², Material: ${hut.buildingMaterial}")

    val tower = RoundTower(6, 4.0, 3)
    println("Round Tower: ${tower.floorArea()} m², Material: ${tower.buildingMaterial}")
}
