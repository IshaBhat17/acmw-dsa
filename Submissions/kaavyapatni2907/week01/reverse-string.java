// Problem: Reverse String
// Link: https://leetcode.com/problems/reverse-string/
// Approach: Two pointers; swap characters from both ends.

class Solution {
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            left++;
            right--;
        }
    }
}

