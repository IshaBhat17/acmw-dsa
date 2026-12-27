# Problem: product of array except self
# Link: https://leetcode.com/problems/product-of-array-except-self/
# Approach: use suffix and prefix product arrays to calculate the product of all elements except self.
# Time: O(n)   Space: O(1)

class Solution(object):
    def productExceptSelf(self, nums):
        ans=[1]*len(nums)
        l = len(nums)

        p =1
        for i in range(0,l):
            ans[i] = p
            p *= nums[i]
            
        s= 1
        for i in range(l-1,-1,-1):
            ans[i] *= s
            s *= nums[i]
        
        return ans


        
