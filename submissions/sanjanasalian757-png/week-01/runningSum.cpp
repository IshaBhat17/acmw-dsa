//Problem : Running Sum of 1d Array
//Link : https://leetcode.com/problems/running-sum-of-1d-array/
//Approach : Traverse the array using for loop, maintain a cumulative sum by adding each element and then storing the updated sum
//Time Complexity : O(n)
//Space Complexity : O(n)

#include <vector>
using namespace std;

class Solution {
public:
    vector<int> runningSum(vector<int>& nums) {
        vector<int> runningSum;
        int sum = 0;

        for(int i=0; i<nums.size(); i++)
        {
            sum+=nums[i];
            runningSum.push_back(sum);
        }

        return runningSum;
    }
};

