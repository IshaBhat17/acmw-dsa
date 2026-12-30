// Problem: Max Consecutive Ones
// Link: https://leetcode.com/problems/max-consecutive-ones/
// Approach: Count consecutive ones and reset the count when a zero occurs.
// Time: O(n)  Space: O(1)

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int max = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                count++;

                if (count > max)
                    max = count;
            }
            else {
                count = 0;
            }
        }

        return max;
    }
}
