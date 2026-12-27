// Problem: max-consecutive-ones
// Link: https://leetcode.com/problems/max-consecutive-ones/
/*
Approach: 
checking for each element is too lengthy. instead, i tried the two pointer approach. i started l at 0, and kept incrementing r till it hit a 0. then, i changed l to r+1 and incremented r. count is r-l, or the original count , whichever is max
*/
// Time: O(n)   Space: O(1)

#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    int findMaxConsecutiveOnes(vector<int>& nums) {
        int count = 0;
        int l = 0;
        int r = 0;
        while (r<(nums.size())) {
            while (r<nums.size() && nums[r] == 1) r++;
            count = max(r-l, count);
            l = r+1;
            r++;
        }
        return count;
    }
};