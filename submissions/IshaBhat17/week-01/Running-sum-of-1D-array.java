// Problem: running-sum-of-1d-array
// Approach:
/* 
I used a single for loop starting from index 1. For every element, I added the previous element (which already contains the cumulative sum) to the current element.
This updates the array in-place, so each position stores the sum of all elements from index 0 up to that position.
This avoids creating an additional array.
*/
// Time: O(n)
// Space: O(1) auxiliary space
class Solution 
{
    public int[] runningSum(int[] nums) 
    {
         for (int i = 1; i < nums.length; i++)
            nums[i] = nums[i] + nums[i - 1];
        return nums;
    }
}
