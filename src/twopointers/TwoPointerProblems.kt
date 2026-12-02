package twopointers

object TwoPointerProblems {

    /*
 * 167. Two Sum II - Input Array Is Sorted
 *
 * Problem Description:
 * Given a 1-indexed integer array numbers sorted in
 * non-decreasing order, find two numbers such that
 * they add up to a given target.
 *
 * Return the indices of the two numbers as a 1-indexed array.
 * Each input has exactly one solution, and you cannot use
 * the same element twice.
 *
 * You must use only constant extra space.
 *
 * Example 1:
 * Input: numbers = [2, 7, 11, 15], target = 9
 * Output: [1, 2]
 *
 * Example 2:
 * Input: numbers = [2, 3, 4], target = 6
 * Output: [1, 3]
 *
 * Example 3:
 * Input: numbers = [-1, 0], target = -1
 * Output: [1, 2]
 *
 * Approach: Two Pointers
 *
 * 1. Initialize left and right pointers at both ends.
 * 2. Calculate the sum of elements at both pointers.
 * 3. If sum equals target, return the 1-based indices.
 * 4. If sum is less than target, move the left pointer forward.
 * 5. If sum is greater than target, move the right pointer backward.
 * 6. Repeat until the target is found.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * n = total number of elements in the array
 */

    fun twoSum(numbers: IntArray, target: Int): IntArray {

        // Initialize pointers at both ends
        var left = 0
        var right = numbers.lastIndex

        while (left < right) {

            val sum = numbers[left] + numbers[right]

            when {
                // Return 1-based indices
                sum == target -> return intArrayOf(left + 1, right + 1)

                // Increase the sum
                sum < target -> left++

                // Decrease the sum
                else -> right--
            }
        }

        return intArrayOf()
    }
}