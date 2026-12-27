// Problem: Remove Duplicates from Sorted Array
// Link: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
// Approach: Use two pointers (write and read) since duplicates in a sorted array are adjacent.
//           Copy nums[read] to nums[write] whenever it differs from nums[write - 1], then return write.
// Time: O(n)   Space: O(1)

class Solution {
    public int removeDuplicates(int[] nums) {
        int write = 1;

        for (int read = 1; read < nums.length; read++) {
            if (nums[read] != nums[write - 1]) {
                nums[write] = nums[read];
                write++;
            }
        }

        return write;
    }
}
