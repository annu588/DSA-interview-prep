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

    /**
     * LeetCode 217. Contains Duplicate (Easy). Prep bank #2.
     * Problem: Return whether a value occurs at least twice.
     * Constraints: 1 <= nums.size <= 100,000 and values fit in Int.
     * Input: nums = [4, 2, 4]
     * Expected output: true
     * Brute-force baseline: Compare every pair of indices. O(n²) time, O(1) space.
     */
    fun containsDuplicate(nums: IntArray): Boolean {
        val seen = mutableSetOf<Int>()
        for (num in nums) {
            if (!seen.add(num)) return true
        }
        return false
    }

    /**
     * LeetCode 49. Group Anagrams (Medium). Prep bank #3.
     * Problem: Group strings whose letter counts match. Group order is arbitrary.
     * Constraints: 1 to 10,000 strings of up to 100 lowercase English letters each. Empty strings are allowed.
     * Input: strs = ["ab", "ba", "aa"]
     * Expected output: [["ab", "ba"], ["aa"]] in any group order
     * Brute-force baseline: Compare each word's letter counts with each existing group representative. O(n²m) time for max length m, O(1) auxiliary space excluding groups.
     */
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val anagramGroups = mutableMapOf<String, MutableList<String>>()

        for (str in strs) {
            val frequency = IntArray(26)

            for (char in str) {
                frequency[char - 'a']++
            }

            val frequencyKey = frequency.joinToString("#")

            anagramGroups.getOrPut(frequencyKey) {
                mutableListOf()
            }.add(str)
        }

        return anagramGroups.values.toList()
    }

    /**
     * LeetCode 128. Longest Consecutive Sequence (Medium). Prep bank #5.
     * Problem: Return the length of the longest run of consecutive integer values, regardless of input order.
     * Constraints: 0 <= nums.size <= 100,000, values are in [-10^9, 10^9], and the target is O(n) time.
     * Input: nums = [8, 4, 6, 5, 4]
     * Expected output: 3
     * Brute-force baseline: Sort a copy and scan adjacent values, skipping duplicates. O(n log n) time, O(n) space.
     */
    fun longestConsecutive(nums: IntArray): Int {
        val numSet = nums.toSet()
        var longestStreak = 0

        for (num in numSet) {
            if (num - 1 !in numSet) {
                var currentNum = num
                var currentStreak = 1

                while (currentNum + 1 in numSet) {
                    currentNum++
                    currentStreak++
                }

                longestStreak = maxOf(longestStreak, currentStreak)
            }
        }

        return longestStreak
    }

    /**
     * LeetCode 560. Subarray Sum Equals K (Medium). Prep bank #6.
     * Problem: Count nonempty contiguous subarrays that sum to k.
     * Constraints: 1 <= nums.size <= 20,000. Values may be negative and are in [-1,000, 1,000].
     * Input: nums = [1, -1, 1], k = 1
     * Expected output: 3
     * Brute-force baseline: Start at each index and extend a running sum. O(n²) time, O(1) space.
     */
    fun subarraySum(nums: IntArray, k: Int): Int {
        val prefixSumFrequency = mutableMapOf(0 to 1)
        var prefixSum = 0
        var subarrayCount = 0

        for (num in nums) {
            prefixSum += num

            val requiredPrefixSum = prefixSum - k

            subarrayCount += prefixSumFrequency.getOrDefault(requiredPrefixSum, 0)

            prefixSumFrequency[prefixSum] =
                prefixSumFrequency.getOrDefault(prefixSum, 0) + 1
        }

        return subarrayCount
    }
}
