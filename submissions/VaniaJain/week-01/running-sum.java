//Problem: Running sum
//Link: https://leetcode.com/problems/running-sum-of-1d-array/
//Approach: loop 1...length of nums array, add current element in nums array to previous element of sums array
//Time: O(n)   Space: O(n)
class Solution {
    public int[] runningSum(int[] nums) {
        int sums[]=new int[nums.length];
        sums[0]=nums[0];
        for(int i=1; i<sums.length; i++)
        {
            sums[i]=sums[i-1]+nums[i];
        }
        return sums;
    }
}
