# Problem: move Zeroes
# Link: https://leetcode.com/problems/move-zeroes/
# Approach: store non-zero elements in the front of the array and fill the rest with zeros.
# Time: O(n)   Space: O(1)

class Solution(object):
    def moveZeroes(self, nums):
        l = 0
        for n in nums:
            if n!=0:
                nums[l]=n
                l +=1
        for i in range(l,len(nums)):
            nums[i]=0
        return nums   
        
        
