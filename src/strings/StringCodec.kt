package strings

/**
 * LeetCode 271. Encode and Decode Strings (Medium). Prep bank #34.
 * Problem: Serialize a list of strings as one string and reconstruct the original list.
 * Constraints: Preserve order, empty strings, and characters used as delimiters.
 * Input: ["", "a#b"]
 * Expected output: encode can produce "0#3#a#b", and decoding must yield ["", "a#b"].
 * Baseline: Write each string's length, a separator, then its exact contents.
 * During decoding, read the length before consuming the payload. O(n) time and
 * O(n) output space, where n is the encoded length.
 */
class StringCodec {
    fun encode(strs: List<String>): String = TODO("Day 1 #34")

    fun decode(encoded: String): List<String> = TODO("Day 1 #34")
}
