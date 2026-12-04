package hashing

/**
 * LeetCode 380. Insert Delete GetRandom O(1) (Medium). Prep bank #11.
 * Problem: Store unique integers and let callers insert, remove, or sample uniformly.
 * Insert and remove return whether the set changed.
 * Constraints: Values fit in Int, there are at most 200,000 calls, and getRandom
 * is called only on a nonempty set. Each operation should average O(1) time.
 * Input: insert(7), insert(7), getRandom(), remove(7), remove(7)
 * Expected output: true, false, 7, true, false
 * Brute-force baseline: Store elements in an array-backed list. Search and remove
 * by value in O(n) time, and sample a random index in O(1) time. Space is O(n).
 */
class RandomizedSet {
    fun insert(value: Int): Boolean = TODO("Day 1 #11")

    fun remove(value: Int): Boolean = TODO("Day 1 #11")

    fun getRandom(): Int = TODO("Day 1 #11")
}
