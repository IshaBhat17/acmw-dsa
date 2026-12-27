class Solution(object):
    def runningSum(self, nums):
        output = []
        for i in range(0,len(nums)):
            sum = 0
            for j in range(0,i+1):
                sum += nums[j]
            output.append(sum)
        return output