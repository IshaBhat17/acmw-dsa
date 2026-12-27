class Solution(object):
    def findMaxConsecutiveOnes(self, nums):
        count = 0
        c=0
        for i in range(0,len(nums)):
            if nums[i]!=1:
                c=0
            else:
                c += 1
            count = max(count,c)
        return count

