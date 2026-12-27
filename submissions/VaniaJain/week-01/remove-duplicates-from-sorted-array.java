//Name: Remove Duplicates from Sorted Array
//Link: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
//Approach: checks if the previous index and the current index have the same number, if not, then the array is updated
//Time: O(n)   Space: O(1)
class Solution {
    public int removeDuplicates(int[] nums) {
        int k=1;
        for(int i=1; i<nums.length; i++)
        {
            if(nums[i]!=nums[i-1])
            {
                nums[k]=nums[i];
                k++;
            }
        }
        return k;
        
    }
}
