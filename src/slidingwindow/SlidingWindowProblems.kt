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
}