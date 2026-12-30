// Problem: Reverse String
// Link: https://leetcode.com/problems/reverse-string/
// Approach: Swap characters from both ends of the array.
// Time: O(n)  Space: O(1)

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
