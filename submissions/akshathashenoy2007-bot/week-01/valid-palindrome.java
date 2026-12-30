// Problem: Valid Palindrome
// Link: https://leetcode.com/problems/valid-palindrome/
// Approach: Clean the string, reverse it, and compare.
// Time: O(n), Space: O(n)

class Solution {
    public boolean isPalindrome(String s) {
        String cleaned = s.toLowerCase().replaceAll("[^a-z0-9]", "");

        String reversed = new StringBuilder(cleaned).reverse().toString();

        return cleaned.equals(reversed);
    }
}
