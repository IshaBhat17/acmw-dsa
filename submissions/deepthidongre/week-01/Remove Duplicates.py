# Problem: remove Duplicates from Sorted Array
# Link: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
# Approach: use two pointers to traverse the array and keep only unique elements.
# Time: O(n)   Space: O(1)

class Solution(object):
    def removeDuplicates(self, nums):
        i=1
        for j in range(1,len(nums)):
            if nums[j]!=nums[i-1]:
                nums[i]=nums[j]
                i+=1
        return i
