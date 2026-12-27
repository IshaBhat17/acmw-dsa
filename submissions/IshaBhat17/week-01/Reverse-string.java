// Problem: reverse-string
// Approach:
/* I used two pointers, one starting at the beginning and the other at the end  of the character array. I swapped the characters at these positions using a temporary  variable, then moved left forward and right backward.
I repeated this until the pointers met or crossed.
*/
// Time: O(n)
// Space: O(1)
class Solution 
{
    public void reverseString(char[] s) 
    {
        int l1 = 0;
        int l2 = s.length - 1;
        while (l1 < l2) 
        {
            char temp = s[l1];
            s[l1] = s[l2];
            s[l2] = temp;
            l1++;
            l2--;
        }
    }
}
