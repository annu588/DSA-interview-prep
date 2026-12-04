package array

object ArrayEasy {
    /*
 * 1. Two Sum
 * Platform: LeetCode. Difficulty: Easy.
 * Constraints: 2 <= nums.size <= 10,000. Values and target are in [-10^9, 10^9].
 *
 * Problem Description:
 * Given an integer array nums and an integer target, return
 * the indices of two numbers such that they add up to target.
 *
 * Each input has exactly one solution, and you cannot use
 * the same element twice. You may return the indices in any order.
 *
 * Example 1:
 * Input: nums = [2, 7, 11, 15], target = 9
 * Output: [0, 1]
 *
 * Example 2:
 * Input: nums = [3, 2, 4], target = 6
 * Output: [1, 2]
 *
 * Example 3:
 * Input: nums = [3, 3], target = 6
 * Output: [0, 1]
 *
 * Approach: HashMap (One Pass)
 *
 * 1. Create a HashMap to store elements and their indices.
 * 2. Iterate through the array.
 * 3. Calculate the complement: target - nums[i].
 * 4. Check if the complement already exists in the HashMap.
 * 5. If found, return the indices of both elements.
 * 6. Otherwise, store the current element and its index.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 *
 * n = total number of elements in the array
 */

    fun twoSum(nums: IntArray, target: Int): IntArray {

        // Store each element along with its index
        val map = mutableMapOf<Int, Int>()

        for (i in nums.indices) {

            // Calculate the required complement
            val complement = target - nums[i]

            // Check if the complement has already been visited
            if (map.containsKey(complement)) {
                return intArrayOf(map[complement]!!, i)
            }

            // Store the current element and its index
            map[nums[i]] = i
        }

        // Return an empty array if no valid pair is found
        return intArrayOf()
    }

    /**
     * LeetCode 977. Squares of a Sorted Array (Easy).
     * Return the squares of the input values in nondecreasing order.
     * Constraints: 1 <= nums.size <= 10,000, values are in [-10,000, 10,000],
     * and nums is sorted in nondecreasing order.
     * Input: nums = [-5, -2, 0, 1, 4]
     * Output: [0, 1, 4, 16, 25]
     * Approach: Compare the squares at both ends and fill the result from right to left.
     * Time: O(n). Extra space: O(1), excluding the result.
     */
    fun sortedSquares(nums: IntArray): IntArray {
        val res = IntArray(nums.size)
        var idx = nums.lastIndex
        var l = 0
        var r = nums.lastIndex
        while (l <= r) {
            val sqrOfRight = nums[r] * nums[r]
            val sqrOfLeft = nums[l] * nums[l]
            if (sqrOfLeft < sqrOfRight) {
                res[idx--] = sqrOfRight
                r--
            } else {
                res[idx--] = sqrOfLeft
                l++
            }
        }
        return res
    }

    /**
     * LeetCode 169. Majority Element (Easy). Prep bank #8.
     * Problem: Return the value that occurs more than half the time.
     * Constraints: 1 <= nums.size <= 50,000 and a strict majority exists.
     * Input: nums = [5, 2, 5]
     * Expected output: 5
     * Brute-force baseline: Count occurrences by rescanning for each candidate. O(n²) time, O(1) space.
     */
    fun majorityElement(nums: IntArray): Int {
        var majority = 0
        var count = 0
        for (num in nums) {
            if (count == 0) {
                majority = num
            }
            if (majority == num) {
                count++
            } else {
                count--
            }
        }
        return majority
    }
}
