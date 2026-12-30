// Problem: Running Sum of 1D Array
// Link: https://leetcode.com/problems/running-sum-of-1d-array/
// Approach: Keep a running total and store it in each position.
// Time: O(n), Space: O(n)

class Solution {
    public int[] runningSum(int[] nums) {
        int[] result = new int[nums.length];
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            result[i] = sum;
        }

        return result;
    }
}
