//https://leetcode.com/problems/running-sum-of-1d-array/
//runtime:1ms
class Solution {
public:
    int findMaxConsecutiveOnes(vector<int>& nums) {
        int start = 0;
        int n = nums.size();
        //vector<int> arr;
        int count = 0;
        int maxcount = 0;
        for(int i=0; i<n; i++)
        {
            if(nums[i] == 1)
            {
                count++;
                if(i == n-1 || nums[i+1]==0)
                {
                    if(count > maxcount)
                    {
                        maxcount = count;
                    }
                    count = 0;
                }
            }
        }
        return maxcount;
    }
};
