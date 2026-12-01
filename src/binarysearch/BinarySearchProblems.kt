package binarysearch

object BinarySearchProblems {
    /*
     * Problem: Binary Search
     * Platform: LeetCode
     * Problem Number: 704
     * Difficulty: Easy
     *
     * Problem Statement:
     * Given an array of integers nums sorted in ascending order
     * and an integer target, write a function to search target
     * in nums.
     *
     * If target exists, return its index.
     * Otherwise, return -1.
     *
     * You must write an algorithm with O(log n) runtime complexity.
     *
     * Example 1:
     * Input: nums = [-1, 0, 3, 5, 9, 12], target = 9
     * Output: 4
     * Explanation: 9 exists in nums and its index is 4.
     *
     * Example 2:
     * Input: nums = [-1, 0, 3, 5, 9, 12], target = 2
     * Output: -1
     * Explanation: 2 does not exist in nums.
     *
     * Constraints:
     * 1 <= nums.length <= 10^4
     * -10^4 < nums[i], target < 10^4
     * All integers in nums are unique.
     * nums is sorted in ascending order.
     *
     * Approach: Binary Search (Iterative)
     *
     * Time Complexity: O(log n)
     * Space Complexity: O(1)
     */

    fun binarySearch(arr: IntArray, target: Int): Int {
        var low = 0
        var high = arr.size - 1

        while (low <= high) {

            // Calculate middle index safely
            val mid = low + (high - low) / 2

            // Target found
            if (arr[mid] == target) {
                return mid
            }

            // Search in the right half
            if (arr[mid] < target) {
                low = mid + 1
            } else {
                // Search in the left half
                high = mid - 1
            }
        }

        // Target not found
        return -1
    }
}