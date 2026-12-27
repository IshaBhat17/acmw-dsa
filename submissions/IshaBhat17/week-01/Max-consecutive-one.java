// Problem: max-consecutive-ones
// Approach:
/* I used two variables: count to track the current consecutive sequence of 1s and maxCount to store the maximum sequence found.
I traversed the array using a for loop. Whenever I encountered 1, I incremented count.  Whenever I encountered 0, I reset count to 0.
After every iteration, I updated maxCount using Math.max()  to preserve the highest count found so far.
*/
// Time: O(n)
// Space: O(1)
class Solution 
{
    public int findMaxConsecutiveOnes(int[] nums) 
  {
        int count = 0;
        int maxCount = 0;
        for (int i = 0; i < nums.length; i++) 
        {
            if (nums[i] == 1) 
            {
                count++;
            }
            else 
            {
                count = 0;
            }
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }
}
