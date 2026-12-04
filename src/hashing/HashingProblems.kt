package hashing

import java.util.PriorityQueue

object HashingProblems {/*
     * 347. Top K Frequent Elements
     * Platform: LeetCode. Difficulty: Medium.
     * Constraints: 1 <= nums.size <= 100,000. Values are in [-10,000, 10,000]. The top-k set is unique and k is between 1 and the number of distinct values.
     *
     * Problem Description:
     * Given an integer array nums and an integer k, return the
     * k most frequent elements. You may return the answer in any order.
     *
     * Example 1:
     * Input: nums = [1, 1, 1, 2, 2, 3], k = 2
     * Output: [1, 2]
     *
     * Example 2:
     * Input: nums = [1], k = 1
     * Output: [1]
     *
     * Approach: HashMap + Min Heap (PriorityQueue)
     *
     * 1. Count the frequency of each element using a HashMap.
     * 2. Create a min heap based on the frequency of elements.
     * 3. Add each element along with its frequency to the heap.
     * 4. If the heap size exceeds k, remove the least frequent element.
     * 5. Extract the remaining k elements from the heap.
     *
     * Time Complexity: O(n + m log(k + 1))
     * Space Complexity: O(m + k)
     *
     * n = total number of elements
     * m = number of unique elements
     * k = number of most frequent elements required
     */

    fun topKFrequent(nums: IntArray, k: Int): IntArray {

        // Min heap based on frequency
        // Pair.first = element, Pair.second = frequency
        val pq = PriorityQueue<Pair<Int, Int>> { first, second ->
            first.second - second.second
        }

        // Store the frequency of each element
        val frequentMap = mutableMapOf<Int, Int>()

        for (num in nums) {
            frequentMap[num] = frequentMap.getOrDefault(num, 0) + 1
        }

        // Add each element along with its frequency to the heap
        for (key in frequentMap.keys) {
            pq.add(Pair(key, frequentMap[key]!!))

            // Remove the least frequent element if heap size exceeds k
            // This ensures the heap retains only the top k frequent elements
            if (pq.size > k) {
                pq.poll()
            }
        }

        // Extract the top k frequent elements from the heap
        val arr = mutableListOf<Int>()

        while (pq.isNotEmpty()) {
            arr.add(pq.poll().first)
        }

        return arr.toIntArray()
    }
}
