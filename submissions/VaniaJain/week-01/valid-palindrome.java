//Problem: Valid Palindrome
//Link: https://leetcode.com/problems/valid-palindrome/
//Approach: left-right pointer approach used
//Time: O(n)  Space: O(1)

class Solution {
    public boolean isPalindrome(String s) {
        int left=0, right=s.length()-1;
        while(left<right)
        {
            //get alphabet/digit from left end
            while(left<right && !Character.isLetterOrDigit(s.charAt(left)))
            left++;
            //get alphabet/digit from right end
            while(left<right && !Character.isLetterOrDigit(s.charAt(right)))
            right--;
            if(Character.toLowerCase(s.charAt(left))!=Character.toLowerCase(s.charAt(right)))
            return false;
            left++;
            right--;
        }
        return true;
    }
}
