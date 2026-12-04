package binarysearch

import kotlin.math.ceil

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
     * Brute force: Scan from left to right. O(n) time and O(1) extra space.
     * Chosen approach: Iterative binary search. Since the array is sorted,
     * comparing the target with the midpoint rules out half the candidates.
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

    /**
     * LeetCode 33. Search in Rotated Sorted Array (Medium).
     * Problem: Return the index of target in a possibly rotated ascending array, or -1 if absent.
     * Constraints: 1 to 5,000 distinct values. Values and target are in [-10,000, 10,000]. Required time is O(log n).
     * Input: nums = [9, 12, 2, 5, 7], target = 5
     * Expected output: 3
     * Brute force: Scan every element for target. O(n) time and O(1) extra space.
     * Chosen approach: Modified binary search. With distinct values, at least
     * one half is sorted. Its bounds tell us which half can contain target,
     * so we can discard the other half.
     * Time: O(log n). Extra space: O(1).
     */
    fun search(nums: IntArray, target: Int): Int {
        var left = 0
        var right = nums.lastIndex

        while (left <= right) {
            val mid = left + (right - left) / 2

            if (nums[mid] == target) return mid

            if (nums[left] <= nums[mid]) {
                // Left half is sorted
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1
                } else {
                    left = mid + 1
                }
            } else {
                // Right half is sorted
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1
                } else {
                    right = mid - 1
                }
            }
        }

        return -1
    }

    /**
     * LeetCode 34. Find First and Last Position of Element in Sorted Array (Medium).
     * Problem: Return the first and last indices of target in a nondecreasing array. Return [-1, -1] if absent.
     * Constraints: 0 to 100,000 entries. Values and target are in [-10^9, 10^9]. Required time is O(log n).
     * Input: nums = [1, 3, 3, 3, 9], target = 3
     * Expected output: [1, 3]
     * Brute force: Scan once and record the first and last matching indices.
     * O(n) time and O(1) extra space.
     * Preferred approach: Use two binary searches to find the first index with
     * a value >= target and the first index with a value > target. Sorted order
     * makes each comparison monotonic, and duplicates form one contiguous run.
     * If the first index is valid and matches target, the last match is one
     * position before the second boundary. O(log n) time and O(1) extra space.
     */
    fun searchRange(nums: IntArray, target: Int): IntArray = TODO()

    /**
     * LeetCode 74. Search a 2D Matrix (Medium).
     * Problem: Return whether target is present. Rows are nondecreasing, and each row starts above the previous row’s last value.
     * Constraints: 1 to 100 rows and columns. Values and target are in [-10,000, 10,000]. Required time is O(log(m × n)).
     * Input: matrix = [[1, 4, 6], [9, 13, 16]], target = 13
     * Expected output: true
     * Brute force: Scan all cells. O(m × n) time and O(1) extra space.
     * Chosen approach: Binary search the row ranges, then search within the
     * candidate row. The sorted, nonoverlapping row ranges let us eliminate
     * half the rows per comparison. Within the candidate row, its sorted
     * values let us halve the remaining search range again.
     * Time: O(log m + log n), equivalent to O(log(m × n)).
     * Extra space: O(1).
     */
    fun searchMatrix(matrix: Array<IntArray>, target: Int): Boolean {
        if (matrix.isEmpty() || matrix[0].isEmpty()) return false

        val rows = matrix.size
        val cols = matrix[0].size

        var top = 0
        var bottom = rows - 1

        while (top <= bottom) {
            val midRow = top + (bottom - top) / 2

            val firstElement = matrix[midRow][0]
            val lastElement = matrix[midRow][cols - 1]

            when {
                target < firstElement -> bottom = midRow - 1

                target > lastElement -> top = midRow + 1

                else -> return searchInRow(matrix[midRow], target)
            }
        }

        return false
    }

    private fun searchInRow(row: IntArray, target: Int): Boolean {
        var left = 0
        var right = row.lastIndex

        while (left <= right) {
            val mid = left + (right - left) / 2

            when {
                row[mid] == target -> return true
                row[mid] < target -> left = mid + 1
                else -> right = mid - 1
            }
        }

        return false
    }

    /**
     * LeetCode 162. Find Peak Element (Medium).
     * Problem: Return the index of any value strictly larger than its neighbors. Treat positions outside the array as negative infinity.
     * Constraints: 1 to 1,000 signed 32-bit integers. Adjacent values differ. Required time is O(log n).
     * Input: nums = [2, 7, 5, 1]
     * Expected output: 1
     * Brute force: Scan the array and check both neighbors at every index.
     * O(n) time and O(1) extra space.
     * Preferred approach: Compare the midpoint with its right neighbor. If
     * the slope rises, keep the right half because it contains a peak. If it
     * falls, keep the midpoint and the left half. Unequal adjacent values and
     * the negative-infinity boundaries guarantee a peak in the retained range.
     * O(log n) time and O(1) extra space.
     */
    fun findPeakElement(nums: IntArray): Int = TODO()

    /**
     * LeetCode 875. Koko Eating Bananas (Medium).
     * Problem: Return the smallest positive eating speed that finishes all piles within h hours. Each hour is spent on one pile, even if it is emptied early.
     * Constraints: 1 to 10,000 piles. Each contains 1 to 10^9 bananas, and piles.size <= h <= 10^9.
     * Input: piles = [4, 9], h = 4
     * Expected output: 4
     * Brute force: Try each speed from 1 upward and scan all piles per speed.
     * O(nM) worst-case time and O(1) extra space for maximum pile size M.
     * Chosen approach: Binary search speeds from 1 to the largest pile size. For each
     * speed, sum the hours per pile, rounding each division up. If the speed
     * meets the deadline, keep it as a candidate and search for a slower one.
     * Faster speeds never take more hours, so feasibility is monotonic.
     * Accumulate hours in a Long to handle large totals.
     * Time: O(n log M) for n piles and maximum pile size M > 1, or O(n) if M = 1.
     * Extra space: O(1).
     */
    fun minEatingSpeed(piles: IntArray, h: Int): Int {
        var l = 1
        var r = piles.max()
        while (l < r) {
            val mid = l + (r - l) / 2
            if (canEat(piles, h, mid)) {
                r = mid
            } else {
                l = mid + 1
            }
        }
        return l
    }

    private fun canEat(piles: IntArray, h: Int, mid: Int): Boolean {
        var hours = 0L
        for (pile in piles) {
            hours += ceil(pile.toDouble() / mid).toLong()
        }
        return (hours <= h)
    }
}

/**
 * LeetCode 153. Find Minimum in Rotated Sorted Array (Medium).
 * Problem: Return the smallest value in a rotated ascending array. A full rotation can leave the array in ascending order.
 * Constraints: 1 to 5,000 unique values in [-5,000, 5,000]. Required time is O(log n).
 * Input: nums = [8, 12, 15, 1, 3]
 * Expected output: 1
 * Brute force: Scan all values for the minimum. O(n) time and O(1) extra space.
 * Chosen approach: Binary search. If the midpoint is greater than the rightmost value,
 * the minimum lies strictly to its right. Otherwise, keep the midpoint
 * and the left half because the midpoint itself may be the minimum. Either
 * comparison rules out about half the remaining candidates.
 * Time: O(log n). Extra space: O(1).
 */
fun findMin(nums: IntArray): Int {
    var left = 0
    var right = nums.lastIndex

    while (left < right) {
        val mid = left + (right - left) / 2

        if (nums[mid] > nums[right]) {
            left = mid + 1
        } else {
            right = mid
        }
    }

    return nums[left]
}
