//https://leetcode.com/problems/running-sum-of-1d-array/
//runtime:1ms
class Solution {
public:
    vector<int> runningSum(vector<int>& nums) {
        vector<int> arr;
        int n = nums.size();
        int sum = 0;
        for( int i=0; i<n; i++)
        {
            sum = sum + nums[i];
            arr.push_back(sum);
        }
       return arr; 
    }
};
