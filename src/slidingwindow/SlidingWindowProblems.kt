package slidingwindow

import kotlin.math.max

object SlidingWindowProblems {

    /*
     * Problem: Longest Substring Without Repeating Characters
     * Platform: LeetCode
     * Problem Number: 3
     * Difficulty: Medium
     *
     * Problem Statement:
     * Given a string s, find the length of the longest substring
     * without repeating characters.
     *
     * A substring is a contiguous sequence of characters.
     *
     * Example 1:
     * Input:  s = "abcabcbb"
     * Output: 3
     * Explanation: "abc" is the longest substring without repeating characters.
     *
     * Example 2:
     * Input:  s = "bbbbb"
     * Output: 1
     * Explanation: "b" is the longest substring without repeating characters.
     *
     * Example 3:
     * Input:  s = "pwwkew"
     * Output: 3
     * Explanation: "wke" is the longest substring without repeating characters.
     *
     * Constraints: 0 <= s.length <= 50,000. The input can contain English
     * letters, digits, symbols, and spaces.
     *
     * Approach: Sliding Window + HashSet
     *
     * Time Complexity: O(n)
     * Space Complexity: O(min(n, character set size))
     */

    fun lengthOfLongestSubstring(s: String): Int {
        var l = 0
        val seen = mutableSetOf<Char>()
        var maxLen = 0

        // Expand the window by moving the right pointer
        for (r in s.indices) {

            // If duplicate character is found, shrink the window
            // by removing characters from the left
            while (seen.contains(s[r])) {
                seen.remove(s[l])
                l++
            }

            // Add current character to the HashSet
            seen.add(s[r])

            // Calculate current window length and update maximum
            maxLen = maxOf(maxLen, r - l + 1)
        }

        return maxLen
    }

    /**
     * LeetCode 340. Longest Substring with At Most K Distinct Characters (Medium).
     * Return the maximum length of a contiguous substring with at most k distinct characters.
     * This implementation accepts a nullable string and returns 0 when s is null
     * or empty, or when k <= 0. Distinct characters are counted as Kotlin Char values.
     * Input: s = "abaccc", k = 2
     * Output: 4 (the substring "accc")
     * Input: s = "abc", k = 0
     * Output: 0
     * Approach: Track character counts and shrink the window when it exceeds k distinct values.
     * Time: O(n). Extra space: O(min(n, k + 1)) for k > 0.
     */
    fun longestSubstringAtMostKDistinct(s: String?, k: Int): Int {
        if (s.isNullOrEmpty() || k <= 0) return 0
        var maxLen = 0
        var l = 0
        val map = mutableMapOf<Char, Int>()
        for (r in s.indices) {
            val rightChar = s[r]
            map[rightChar] = map.getOrDefault(rightChar, 0) + 1
            while (map.size > k) {
                val leftChar = s[l]
                map[leftChar] = map.getValue(leftChar) - 1
                if (map[leftChar] == 0) {
                    map.remove(leftChar)
                }
                l++
            }
            maxLen = maxOf(maxLen, r - l + 1)
        }
        return maxLen
    }

    /**
     * LeetCode 424. Longest Repeating Character Replacement (Medium). Prep bank #14.
     * Problem: Return the longest substring that can become a single repeated letter with at most k replacements.
     * Constraints: 1 <= s.length <= 100,000, uppercase English letters only, and 0 <= k <= s.length.
     * Input: s = "ABBA", k = 1
     * Expected output: 3
     * Brute-force baseline: Extend from each start while tracking the highest letter frequency. O(n²) time and O(1) space for the fixed alphabet.
     */
    fun characterReplacement(s: String, k: Int): Int {
        val freqMap = mutableMapOf<Char, Int>()
        var maxFree = 0
        var longestLen = 0
        var l = 0
        for (r in s.indices) {
            val rightChar = s[r]
            freqMap[rightChar] = freqMap.getOrDefault(rightChar, 0) + 1
            maxFree = maxOf(maxFree, freqMap.getValue(rightChar))
            while (r - l + 1 - maxFree > k) {
                val leftChar = s[l]
                freqMap[leftChar] = freqMap.getValue(leftChar) - 1
                l++
            }
            longestLen = maxOf(longestLen, r - l + 1)
        }
        return longestLen
    }

    /**
     * LeetCode 209. Minimum Size Subarray Sum (Medium). Prep bank #15.
     * Problem: Return the shortest contiguous length with sum at least target, or 0 if none qualifies.
     * Constraints: target and all elements are positive. 1 <= nums.size <= 100,000.
     * Input: target = 6, nums = [1, 2, 4, 1]
     * Expected output: 2
     * Brute-force baseline: For each start, accumulate until reaching the target or the end. O(n²) time, O(1) space.
     */
    fun minSubArrayLen(target: Int, nums: IntArray): Int = TODO("Day 1 #15")

    /**
     * LeetCode 567. Permutation in String (Medium). Prep bank #16.
     * Problem: Return whether a substring of s2 is a permutation of s1.
     * Constraints: Both strings have 1 to 10,000 lowercase English letters.
     * Input: s1 = "ab", s2 = "cabd"
     * Expected output: true
     * Brute-force baseline: Recount letters from scratch in each candidate window and compare with s1. O(nm) time, O(1) space for the fixed alphabet.
     */
    fun checkInclusion(s1: String, s2: String): Boolean {
        if (s1.length > s2.length) return false

        val targetFrequency = IntArray(26)
        val windowFrequency = IntArray(26)
        val windowSize = s1.length

        for (char in s1) {
            targetFrequency[char - 'a']++
        }

        for (right in s2.indices) {
            // Expand the window
            windowFrequency[s2[right] - 'a']++

            // Remove the outgoing character
            if (right >= windowSize) {
                val left = right - windowSize
                windowFrequency[s2[left] - 'a']--
            }

            // Compare frequencies once the window is complete
            if (right >= windowSize - 1 &&
                hasSameFrequency(targetFrequency, windowFrequency)
            ) {
                return true
            }
        }

        return false
    }

    private fun hasSameFrequency(
        targetFrequency: IntArray,
        windowFrequency: IntArray
    ): Boolean {
        for (index in targetFrequency.indices) {
            if (targetFrequency[index] != windowFrequency[index]) {
                return false
            }
        }

        return true
    }

    /**
     * LeetCode 438. Find All Anagrams in a String (Medium). Prep bank #17.
     * Problem: Return the start indices of all substrings of s that are anagrams of p.
     * Constraints: Both strings are nonempty and contain only lowercase English letters.
     * Input: s = "abab", p = "ab"
     * Expected output: [0, 1, 2]
     * Brute-force baseline: Rebuild each length-p window's letter counts. O(nm) time, O(1) space excluding output for the fixed alphabet.
     */
    fun findAnagrams(s: String, p: String): List<Int> {
        val result = mutableListOf<Int>()

        if (p.length > s.length) return result

        val targetFrequency = IntArray(26)
        val windowFrequency = IntArray(26)
        val windowSize = p.length

        for (char in p) {
            targetFrequency[char - 'a']++
        }

        for (right in s.indices) {
            // Add incoming character
            windowFrequency[s[right] - 'a']++

            // Remove outgoing character
            if (right >= windowSize) {
                val outgoingIndex = right - windowSize
                windowFrequency[s[outgoingIndex] - 'a']--
            }

            // Compare frequencies when window is complete
            if (right >= windowSize - 1 &&
                targetFrequency.contentEquals(windowFrequency)
            ) {
                val startIndex = right - windowSize + 1
                result.add(startIndex)
            }
        }

        return result
    }
    /**
     * LeetCode 643. Maximum Average Subarray I (Easy). Prep bank #18.
     * Problem: Return the maximum average among contiguous subarrays of exactly k elements.
     * Constraints: 1 <= k <= nums.size <= 100,000. Values may be negative.
     * Input: nums = [-2, 6, 4], k = 2
     * Expected output: 5.0
     * Brute-force baseline: Recompute the sum for every length-k window. O(nk) time, O(1) space.
     */
    fun findMaxAverage(nums: IntArray, k: Int): Double = TODO("Day 1 #18")

    /**
     * LeetCode 239. Sliding Window Maximum (Hard). Prep bank #19.
     * Problem: Return each length-k window's maximum, from left to right.
     * Constraints: 1 <= k <= nums.size <= 100,000.
     * Input: nums = [2, 5, 1, 4], k = 2
     * Expected output: [5, 5, 4]
     * Brute-force baseline: Scan each window independently for its largest element. O(nk) time, O(1) space excluding output.
     */
    fun maxSlidingWindow(nums: IntArray, k: Int): IntArray = TODO("Day 1 #19")

    /**
     * LeetCode 904. Fruit Into Baskets (Medium). Prep bank #20.
     * Problem: Return the longest contiguous run with at most two distinct fruit types.
     * Constraints: 1 <= fruits.size <= 100,000 and each type is in [0, fruits.size).
     * Input: fruits = [0, 1, 0, 2]
     * Expected output: 3
     * Brute-force baseline: Extend from every start until seeing a third type. O(n²) time, O(1) space.
     */
    fun totalFruit(fruits: IntArray): Int = TODO("Day 1 #20")

    /**
     * LeetCode 76. Minimum Window Substring (Hard). Prep bank #21.
     * Problem: Return the shortest substring of s containing every character count in t, or an empty string if no window qualifies.
     * Constraints: Both strings have 1 to 100,000 upper- or lowercase English letters. A valid minimum is unique.
     * Input: s = "XAABY", t = "AB"
     * Expected output: "AB"
     * Brute-force baseline: Extend from each start, tracking required counts until the window covers t. O(n² + m) time, O(1) space for the fixed alphabet.
     */
    fun minWindow(s: String, t: String): String = TODO("Day 1 #21")

    /**
     * LeetCode 1004. Max Consecutive Ones III (Medium). Prep bank #22.
     * Problem: Return the longest contiguous run of ones possible after flipping at most k zeros.
     * Constraints: 1 <= nums.size <= 100,000, values are binary, and 0 <= k <= nums.size.
     * Input: nums = [1, 0, 1, 1, 0], k = 1
     * Expected output: 4
     * Brute-force baseline: Extend from each start and stop when the zero count exceeds k. O(n²) time, O(1) space.
     */
    fun longestOnes(nums: IntArray, k: Int): Int {

    }
}
