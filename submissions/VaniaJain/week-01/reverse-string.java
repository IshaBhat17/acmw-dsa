//Problem Name: Reverse String
//Link: https://leetcode.com/problems/reverse-string/
//Approach: divide the char array into halves, swap the elements in the 1st half with the corresponding elements in the 2nd half
//Time: O(n)   Space: O(1)
class Solution {
    public void reverseString(char[] s) {
        for(int i=0; i<s.length/2; i++)
        {
            char temp=s[i];
            s[i]=s[s.length-i-1];
            s[s.length-i-1]=temp;
        }
    }
}
