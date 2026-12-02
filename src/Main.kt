import array.ArrayMedium.sortZeroOneTwo
import kotlin.random.Random

fun main() {
    val random = Random(42)
    val nums = IntArray(20) { random.nextInt(2) }
    sortZeroOneTwo(nums)
    println("Processed ${nums.size} elements")
    println(nums.contentToString())
}
