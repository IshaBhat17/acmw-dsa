//name: move zeroes
//link: https://leetcode.com/problems/move-zeroes/
//approach: read numbers, identify which ones are non zeros and write them into the array accordingly
//time: O(n)  space: O(1)

class Solution {
    public void moveZeroes(int[] nums) {
        int write=0;
        for(int read=0; read<nums.length; read++)
        {
            if(nums[read]!=0)
            {
            nums[write]=nums[read];
            write++;
            }
        }
        while(write<nums.length)
        {
        nums[write]=0;
        write++;
        }
    }
}
