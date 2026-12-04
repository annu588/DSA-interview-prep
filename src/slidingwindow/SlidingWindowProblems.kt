package slidingwindow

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
}
