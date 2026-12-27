// Problem: Running Sum of 1D Array
// Link: https://leetcode.com/problems/running-sum-of-1d-array/
// Approach: Traverse the array and keep adding each element to a running sum.


class Solution {
    public int[] runningSum(int[] nums) {
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
            nums[i] = sum;
        }

        return nums;
    }
}
