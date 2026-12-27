// Problem: Valid Anagram
// Link: https://leetcode.com/problems/valid-anagram/description/
// Approach: check equal length, count char frequencies in an int[26] array (increment for s, decrement for t), verify all counts are 0
// Time: O(n)   Space: O(1)

class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] counts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
            counts[t.charAt(i) - 'a']--;
        }

        for (int count : counts) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }
}
