/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd expand around every character and every gap as a palindrome center.
 * - Each successful expansion counts one palindrome, covering both odd and even lengths.
 * Time complexity: O(n^2) worst case for string length n.
 * Space complexity: O(1) auxiliary space.
 */

// 647. Palindromic Substrings
// https://leetcode.com/problems/palindromic-substrings/
// NeetCode 150: https://neetcode.io/problems/palindromic-substrings/question?list=neetcode150
// O(n^2) time and O(1) space.
class Solution {

    public int countSubstrings(String s) {
        
        int count = 0;
        for (int i = 0; i < s.length(); i++) {

            // Odd-length palindromes
            count += expand(s, i, i);

            // Even-length palindromes
            count += expand(s, i, i + 1);
        }

        return count;
    }

    private int expand(String s, int left, int right) {

        int count = 0;

        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {

            count++;

            left--;
            right++;
        }

        return count;
    }
}


