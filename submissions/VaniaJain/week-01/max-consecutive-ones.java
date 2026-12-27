//Name: Max Consecutive Ones
//Link: https://leetcode.com/problems/max-consecutive-ones/
//Approach: find out the no. of times 1 appears consecutively, then compare it with the max counter
//Time: O(n)  Space: O(1)
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max=0, cons=0;
        for(int num:nums)
        {
            if(num==1)
            {
            cons=cons+1;
            if(cons>max)
            max=cons;
            }
            else
            cons=0;
        }
        return max;
    }
}
