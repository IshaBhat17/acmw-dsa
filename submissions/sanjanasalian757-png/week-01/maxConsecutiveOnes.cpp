//Problem : Max Consecutive Ones
//Link : https://leetcode.com/problems/max-consecutive-ones/
//Approach : Used a for loop to traverse the array and increment the count for consecutive 1s, count is reset to 0 when 1s are not consecutive and max is updated whenever a longer sequence is found.
//Time Complexity : O(n)
//Space Complexity :O(1)

#include <vector>
using namespace std;

class Solution {
public:
    int findMaxConsecutiveOnes(vector<int>& nums) {
        int count = 0;
        int max = 0;

        for(int i=0; i<nums.size(); i++)
        {
            if(nums[i]==1)
                count++;
            else
                count=0;

            if(count>max)
                max=count;
        }
        return max;
    }
};
