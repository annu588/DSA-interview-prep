package array

object ArrayMedium {
    // Helper function to swap two elements
    fun swap(nums: IntArray, a: Int, b: Int) {
        val temp = nums[a]
        nums[a] = nums[b]
        nums[b] = temp
    }

    /*
 * 238. Product of Array Except Self
 * Platform: LeetCode. Difficulty: Medium.
 * Constraints: 2 <= nums.size <= 100,000. Each value is in [-30, 30]. Prefix, suffix, and output products fit in a signed 32-bit integer.
 *
 * Problem Description:
 * Given an integer array nums, return an array answer such
 * that answer[i] is equal to the product of all elements
 * of nums except nums[i].
 *
 * You must solve the problem in O(n) time without using
 * the division operator.
 *
 * Example 1:
 * Input: nums = [1, 2, 3, 4]
 * Output: [24, 12, 8, 6]
 *
 * Example 2:
 * Input: nums = [-1, 1, 0, -3, 3]
 * Output: [0, 0, 9, 0, 0]
 *
 * Approach: Prefix and Suffix Product
 *
 * 1. Initialize a result array of the same size as nums.
 * 2. Set the first element of the result array to 1.
 * 3. Traverse from left to right to calculate prefix products.
 * 4. Initialize a suffix product variable to 1.
 * 5. Traverse from right to left.
 * 6. Multiply each prefix product by the current suffix product.
 * 7. Update the suffix product with the current element.
 * 8. Return the result array.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1), excluding the output array.
 *
 * n = total number of elements in the array
 */

    fun productExceptSelf(nums: IntArray): IntArray {

        val resArray = IntArray(nums.size)

        // No elements exist to the left of the first element
        resArray[0] = 1

        // Calculate prefix products from left to right
        for (i in 1 until resArray.size) {
            resArray[i] = resArray[i - 1] * nums[i - 1]
        }

        // No elements exist to the right of the last element
        var suf = 1

        // Calculate suffix products from right to left
        for (j in nums.lastIndex downTo 0) {

            // Multiply prefix product by suffix product
            resArray[j] = resArray[j] * suf

            // Update suffix product for the next iteration
            suf *= nums[j]
        }

        return resArray
    }

    /*
 * 11. Container With Most Water
 * Platform: LeetCode. Difficulty: Medium.
 * Constraints: 2 <= height.size <= 100,000. Each height is in [0, 10,000].
 *
 * Problem Description:
 * Given an integer array height of length n, where each
 * element represents the height of a vertical line.
 *
 * Find two lines that, together with the x-axis, form
 * a container that holds the maximum amount of water.
 *
 * Return the maximum amount of water a container can store.
 * You cannot slant the container.
 *
 * Example 1:
 * Input: height = [1, 8, 6, 2, 5, 4, 8, 3, 7]
 * Output: 49
 *
 * Example 2:
 * Input: height = [1, 1]
 * Output: 1
 *
 * Approach: Two Pointers
 *
 * 1. Initialize left and right pointers at both ends.
 * 2. Calculate the width between the two pointers.
 * 3. Calculate the effective height using the shorter line.
 * 4. Calculate the area using width * height.
 * 5. Update the maximum area found so far.
 * 6. Move the pointer pointing to the shorter line inward.
 * 7. Repeat until both pointers meet.
 * 8. Return the maximum area.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * n = total number of elements in the array
 */

    fun maxArea(height: IntArray): Int {

        // Initialize pointers at both ends
        var l = 0
        var r = height.lastIndex

        // Store the maximum water capacity
        var maxWater = 0

        while (l < r) {

            // Calculate the width of the container
            val width = r - l

            // Water capacity is limited by the shorter line
            val h = minOf(height[l], height[r])

            // Calculate the current container area
            val area = width * h

            // Update the maximum area
            maxWater = maxOf(maxWater, area)

            // Move the shorter line's pointer to potentially
            // find a taller line and increase the area
            if (height[l] < height[r]) {
                l++
            } else {
                r--
            }
        }

        return maxWater
    }

    /*
 * 287. Find the Duplicate Number
 * Platform: LeetCode. Difficulty: Medium.
 * Constraints: 1 <= n <= 100,000. The array has n + 1 entries in [1, n], and exactly one distinct value repeats.
 *
 * Problem Description:
 * Given an array nums containing n + 1 integers where
 * each integer is in the range [1, n] inclusive.
 *
 * There is only one repeated number in nums.
 * Return this repeated number.
 *
 * You must solve the problem without modifying the array
 * and using only constant extra space.
 *
 * Example 1:
 * Input: nums = [1, 3, 4, 2, 2]
 * Output: 2
 *
 * Example 2:
 * Input: nums = [3, 1, 3, 4, 2]
 * Output: 3
 *
 * Example 3:
 * Input: nums = [3, 3, 3, 3, 3]
 * Output: 3
 *
 * Approach: Floyd's Cycle Detection (Slow and Fast Pointers)
 *
 * 1. Treat each array element as a pointer to another index.
 * 2. Initialize slow and fast pointers at index 0.
 * 3. Move slow one step and fast two steps at a time.
 * 4. Continue until both pointers meet inside the cycle.
 * 5. Reset the slow pointer to index 0.
 * 6. Move both pointers one step at a time.
 * 7. The point where they meet is the duplicate number.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * n = total number of elements in the array
 */

    fun findDuplicate(nums: IntArray): Int {

        var slow = 0
        var fast = 0

        // Phase 1: Detect the cycle
        do {
            slow = nums[slow]
            fast = nums[nums[fast]]
        } while (slow != fast)

        // Reset slow pointer to the starting position
        slow = 0

        // Phase 2: Find the starting point of the cycle
        while (slow != fast) {
            slow = nums[slow]
            fast = nums[fast]
        }

        // The cycle entry point is the duplicate number
        return slow
    }

    /*
 * 75. Sort Colors
 * Platform: LeetCode. Difficulty: Medium.
 * Constraints: 1 <= nums.size <= 300. Each value is 0, 1, or 2. The examples show nums after in-place mutation.
 *
 * Problem Description:
 * Given an array nums containing n objects colored red,
 * white, or blue, sort them in-place so that objects of
 * the same color are adjacent.
 *
 * Use the integers 0, 1, and 2 to represent red, white,
 * and blue respectively.
 *
 * You must solve this problem without using the built-in
 * sorting function.
 *
 * Example 1:
 * Input: nums = [2, 0, 2, 1, 1, 0]
 * Output: [0, 0, 1, 1, 2, 2]
 *
 * Example 2:
 * Input: nums = [2, 0, 1]
 * Output: [0, 1, 2]
 *
 * Approach: Dutch National Flag Algorithm (Three Pointers)
 *
 * 1. Initialize low and mid pointers at index 0.
 * 2. Initialize high pointer at the last index.
 * 3. Traverse the array while mid <= high.
 * 4. If nums[mid] == 0:
 *    Swap low and mid, then increment both pointers.
 * 5. If nums[mid] == 1:
 *    Increment mid because it is already correctly placed.
 * 6. If nums[mid] == 2:
 *    Swap mid and high, then decrement high.
 *    Do not increment mid because the swapped element
 *    has not been processed yet.
 * 7. Continue until all elements are sorted.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * n = total number of elements in the array
 */

    fun sortColors(nums: IntArray): Unit {

        // Initialize three pointers
        var low = 0
        var mid = 0
        var high = nums.lastIndex

        while (mid <= high) {

            if (nums[mid] == 0) {

                // Move 0 to the left partition
                swap(nums, low, mid)
                low++
                mid++

            } else if (nums[mid] == 1) {

                // Keep 1 in the middle partition
                mid++

            } else {

                // Move 2 to the right partition
                swap(nums, mid, high)
                high--

                // Do not increment mid because the swapped
                // element still needs to be processed
            }
        }
    }

    /**
     * Binary-array practice. Sort nums in place by moving zeros before ones.
     * Constraints: nums can be empty and contains only 0 and 1.
     * Input: nums = [1, 0, 1, 0]
     * Output: nums = [0, 0, 1, 1] after mutation
     * Approach: Scan once and swap each zero into the next leading position.
     * Time: O(n). Extra space: O(1).
     */
    fun sortZeroOneTwo(nums: IntArray) {
        var read = 0
        var write  = 0
        while (read<nums.size){
            if (nums[read] ==0){
                swap(nums,read,write)
                read++
                write++
            } else{
                read++
            }
        }
    }

    /**
     * LeetCode 31. Next Permutation (Medium, pending implementation).
     * Rearrange nums into the next lexicographically larger permutation.
     * If it is already the largest permutation, rearrange it in ascending order.
     * Constraints: 1 <= nums.size <= 100, 0 <= nums[i] <= 100,
     * and the change must be in place with O(1) extra space.
     * Input: nums = [1, 3, 2]
     * Expected output: nums = [2, 1, 3] after mutation
     * Input: nums = [2, 1]
     * Expected output: nums = [1, 2] after mutation
     */
    fun nextPermutation(nums: IntArray): Unit {

    }
}
