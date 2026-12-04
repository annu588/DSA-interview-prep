package twopointers

object TwoPointerProblems {

    /*
 * 167. Two Sum II - Input Array Is Sorted
 * Platform: LeetCode. Difficulty: Medium.
 * Constraints: 2 <= numbers.size <= 30,000. Values and target are in [-1,000, 1,000]. Use O(1) extra space.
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

    /*
 * 15. 3Sum
 * Platform: LeetCode. Difficulty: Medium.
 * Constraints: 3 <= nums.size <= 3,000. Values are in [-100,000, 100,000].
 *
 * Problem Description:
 * Given an integer array nums, return all unique triplets
 * [nums[i], nums[j], nums[k]] such that:
 *
 * i != j, i != k, j != k
 * nums[i] + nums[j] + nums[k] == 0
 *
 * The solution must not contain duplicate triplets.
 *
 * Example 1:
 * Input: nums = [-1, 0, 1, 2, -1, -4]
 * Output: [[-1, -1, 2], [-1, 0, 1]]
 *
 * Example 2:
 * Input: nums = [0, 1, 1]
 * Output: []
 *
 * Example 3:
 * Input: nums = [0, 0, 0]
 * Output: [[0, 0, 0]]
 *
 * Approach: Sorting + Two Pointers
 *
 * 1. Sort the array in ascending order.
 * 2. Iterate through the array and fix the first element.
 * 3. Skip duplicate first elements to avoid duplicate triplets.
 * 4. Initialize left and right pointers for the remaining array.
 * 5. Calculate the sum of all three elements.
 * 6. If sum equals zero, add the triplet and skip duplicates.
 * 7. If sum is less than zero, move the left pointer forward.
 * 8. If sum is greater than zero, move the right pointer backward.
 * 9. Return all unique triplets.
 *
 * Time Complexity: O(n²)
 * Space Complexity: O(1) auxiliary space, excluding sorting
 *                   and the result list.
 *
 * n = total number of elements in the array
 */

    fun threeSum(nums: IntArray): List<List<Int>> {

        // Sort the array to apply the two-pointer approach
        nums.sort()

        val ansArray = mutableListOf<List<Int>>()

        for (i in 0 until nums.size - 2) {

            // Skip duplicate first elements
            if (i > 0 && nums[i] == nums[i - 1]) continue

            // Initialize left and right pointers
            var l = i + 1
            var r = nums.lastIndex

            while (l < r) {

                val sum = nums[i] + nums[l] + nums[r]

                when {
                    sum == 0 -> {

                        // Add the triplet to the result
                        ansArray.add(listOf(nums[i], nums[l], nums[r]))

                        // Move both pointers
                        l++
                        r--

                        // Skip duplicate left elements
                        while (l < r && nums[l] == nums[l - 1]) {
                            l++
                        }

                        // Skip duplicate right elements
                        while (l < r && nums[r] == nums[r + 1]) {
                            r--
                        }
                    }

                    // Increase the sum
                    sum < 0 -> {
                        l++
                    }

                    // Decrease the sum
                    else -> {
                        r--
                    }
                }
            }
        }

        return ansArray
    }

    /**
     * LeetCode 125. Valid Palindrome (Easy). Prep bank #23.
     * Problem: Check whether the string reads the same both ways after retaining only alphanumeric characters and ignoring case.
     * Constraints: 1 <= s.length <= 200,000, with printable ASCII input.
     * Input: s = "A-b-a!"
     * Expected output: true
     * Brute-force baseline: Build a filtered lowercase string and compare it with its reverse. O(n) time, O(n) space.
     */
    fun isPalindrome(s: String): Boolean = TODO("Day 1 #23")

    /**
     * LeetCode 42. Trapping Rain Water (Hard). Prep bank #27.
     * Problem: Return the total water trapped above unit-width bars.
     * Constraints: 1 <= height.size <= 20,000 and each height is in [0, 100,000].
     * Input: height = [3, 0, 2, 0, 3]
     * Expected output: 7
     * Brute-force baseline: For each position, scan both sides for their tallest bars. O(n²) time, O(1) space.
     */
    fun trap(height: IntArray): Int {
        var leftMax = 0
        var rightMax = 0
        var left = 0
        var right = height.lastIndex
        var trappedWater = 0

        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] > leftMax) {
                    leftMax = height[left]
                } else {
                    trappedWater += leftMax - height[left]
                }
                left++
            } else {
                if (height[right] > rightMax) {
                    rightMax = height[right]
                } else {
                    trappedWater += rightMax - height[right]
                }
                right--
            }
        }

        return trappedWater
    }

    /**
     * LeetCode 26. Remove Duplicates from Sorted Array (Easy). Prep bank #28.
     * Problem: Return the number of distinct values and put them in the first k positions in sorted order.
     * Constraints: 1 <= nums.size <= 30,000. Input is sorted and the result must be written in place.
     * Input: nums = [1, 1, 2, 2, 4]
     * Expected output: k = 3, prefix = [1, 2, 4]
     * Brute-force baseline: Build a temporary list of distinct values by scanning sorted runs, then copy it back. O(n) time, O(n) auxiliary space.
     */
    fun removeDuplicates(nums: IntArray): Int {
        if (nums.isEmpty()) return 0

        var writeIndex = 1

        for (readIndex in 1 until nums.size) {
            if (nums[readIndex] != nums[writeIndex - 1]) {
                nums[writeIndex] = nums[readIndex]
                writeIndex++
            }
        }

        return writeIndex
    }

    /**
     * LeetCode 283. Move Zeroes (Easy). Prep bank #30.
     * Problem: Move zeros to the end in place while preserving the order of nonzero values.
     * Constraints: 1 <= nums.size <= 10,000, values fit in Int, and copying the array is prohibited.
     * Input: nums = [0, 5, 0, 2]
     * Expected output: nums becomes [5, 2, 0, 0]
     * Brute-force baseline: For each nonzero after a gap, shift it left with adjacent swaps. O(n²) time, O(1) space.
     */
    fun moveZeroes(nums: IntArray) {
        var writeIndex = 0

        for (readIndex in nums.indices) {
            if (nums[readIndex] != 0) {
                val temp = nums[readIndex]
                nums[readIndex] = nums[writeIndex]
                nums[writeIndex] = temp

                writeIndex++
            }
        }
    }
}
