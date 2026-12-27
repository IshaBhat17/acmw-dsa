// Problem: valid-palindrome
// Approach:
/*I used two pointers, one starting at the beginning and the other at the end of the string.
I converted the string to lowercase and used Character.isLetterOrDigit() to skip spaces and special characters.
If both characters were alphanumeric, I compared them.If they didn't match, I returned false.
 Otherwise, I moved both pointers towards the centre.
If all valid characters matched, I returned true.
*/
// Time: O(n)
// Space: O(n) 
import java.util.*;
class Solution 
{
    public boolean isPalindrome(String s) 
  {
        s = s.toLowerCase();
        int left = 0;
        int right = s.length() - 1;
        while (left < right) 
        {
            if (!Character.isLetterOrDigit(s.charAt(left)))
                left++;
            else if (!Character.isLetterOrDigit(s.charAt(right)))
                right--;
            else 
            {
                if (s.charAt(left) != s.charAt(right)) 
                    return false;
                left++;
                right--;
            }
        }
        return true;
    }
}
