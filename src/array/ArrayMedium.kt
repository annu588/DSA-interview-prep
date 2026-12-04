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

    /**
     * LeetCode 229. Majority Element II (Medium). Prep bank #9.
     * Problem: Return all values appearing more than floor(n / 3) times.
     * Constraints: 1 <= nums.size <= 50,000. Return each qualifying value once.
     * Input: nums = [1, 2, 1, 2, 3]
     * Expected output: [1, 2] in any order
     * Brute-force baseline: Rescan the input to count each candidate and avoid adding duplicates. O(n²) time, O(1) space excluding output.
     */
    fun majorityElementII(nums: IntArray): List<Int> {
        val ansList = mutableListOf<Int>()
        var majority1 = 0
        var majority2 = 0
        var count1 = 0
        var count2 = 0
        for (num in nums){
            when{
                num == majority1 -> count1++
                num == majority2 -> count2++
                count1 == 0 ->{
                    majority1 = num
                    count1 = 1
                }
                count2 == 0 ->{
                    majority2 = num
                    count2 = 1
                }
                else ->{
                    count1--
                    count2--
                }
            }
        }

        // verify majority
        count1 = 0
        count2 = 0
        for (num in nums){
            if (num == majority1)
                count1++
            else if (num == majority2)
                count2++
        }
        if (count1 > nums.size/3)ansList.add(majority1)

        if (count2 > nums.size/3) ansList.add(majority2)
        return ansList
    }

    /**
     * LeetCode 48. Rotate Image (Medium).
     * Problem: Rotate a square matrix 90 degrees clockwise in place.
     * Constraints: 1 <= n <= 20, every row has n entries, and values are in
     * [-1,000, 1,000]. The rotation must use the supplied matrix.
     * Input: matrix = [[1, 2], [3, 4]]
     * Expected output: matrix becomes [[3, 1], [4, 2]].
     * Brute-force baseline: Write each cell to its rotated position in a second
     * matrix and copy the result back. O(n²) time and O(n²) extra space.
     * Approach: Transpose across the main diagonal, then reverse each row.
     * Time: O(n²). Extra space: O(1).
     */
    fun rotate(matrix: Array<IntArray>) {
        for (row in matrix.indices) {
            for (column in row + 1 until matrix.size) {
                val value = matrix[row][column]
                matrix[row][column] = matrix[column][row]
                matrix[column][row] = value
            }
        }
        for (row in matrix) {
            var left = 0
            var right = row.lastIndex
            while (left < right) {
                swap(row, left, right)
                left++
                right--
            }
        }
    }

    /**
     * LeetCode 73. Set Matrix Zeroes (Medium).
     * Problem: For every original zero, set its entire row and column to zero in place.
     * Constraints: The matrix is rectangular with 1 to 200 rows and columns.
     * Values fit in a signed 32-bit integer.
     * Input: matrix = [[1, 2, 0], [4, 5, 6]]
     * Expected output: matrix becomes [[0, 0, 0], [4, 5, 0]].
     * Brute-force baseline: Copy the matrix, then zero a row and column in the
     * original for every zero found in the copy. O(mn(m + n)) time and O(mn) extra space.
     * Approach: Mark the rows and columns containing original zeros in two
     * Boolean arrays. On a second pass, zero cells in any marked row or column.
     * Time: O(mn). Extra space: O(m + n).
     */
    fun setZeroes(matrix: Array<IntArray>) {
        val zeroRows = BooleanArray(matrix.size)
        val zeroColumns = BooleanArray(matrix[0].size)

        for (row in matrix.indices) {
            for (column in zeroColumns.indices) {
                if (matrix[row][column] == 0) {
                    zeroRows[row] = true
                    zeroColumns[column] = true
                }
            }
        }
        for (row in matrix.indices) {
            for (column in zeroColumns.indices) {
                if (zeroRows[row] || zeroColumns[column]) {
                    matrix[row][column] = 0
                }
            }
        }
    }

    /**
     * LeetCode 56. Merge Intervals (Medium). Prep bank #12.
     * Problem: Combine all overlapping closed intervals. Intervals sharing an endpoint overlap.
     * Constraints: 1 to 10,000 intervals, each a [start, end] pair with
     * 0 <= start <= end <= 10,000.
     * Input: intervals = [[1, 2], [2, 4], [7, 8]]
     * Expected output: [[1, 4], [7, 8]]
     * Input: intervals = [[6, 8], [1, 5], [2, 4]]
     * Expected output: [[1, 5], [6, 8]]
     * Brute-force baseline: Repeatedly scan for any overlapping pair and replace it with its union. O(n³) worst-case time, O(n) space.
     * Approach: Sort the input array by start, then merge into the last output interval.
     * Time: O(n log n). Space: O(n), including the merged intervals.
     */
    fun merge(intervals: Array<IntArray>): Array<IntArray> {
        intervals.sortBy { it[0] }

        val mergedIntervals = mutableListOf<IntArray>()

        for (interval in intervals) {
            val start = interval[0]
            val end = interval[1]

            if (mergedIntervals.isEmpty() ||
                start > mergedIntervals.last()[1]
            ) {
                mergedIntervals.add(intArrayOf(start, end))
            } else {
                val lastInterval = mergedIntervals.last()
                lastInterval[1] = maxOf(lastInterval[1], end)
            }
        }

        return mergedIntervals.toTypedArray()
    }
}
