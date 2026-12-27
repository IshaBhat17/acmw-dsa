// Problem: running-sum-of-1d-array
// Link: https://leetcode.com/problems/running-sum-of-1d-array/
// Approach: create an array with the same size as the nums array, then put the 0th index as the first element of nums. for indices from 1, result array of index i will be the sum of the index i-1 of the result array + index i of the original array
// Time: O(n)   Space: O(n)

#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    vector<int> runningSum(vector<int>& nums) {
        int n = nums.size();
        vector<int> sums(n);
        sums[0] = nums[0];

        for (int i = 1; i<n; i++) {
            sums[i] = sums[i-1] + nums[i];
        }

        return sums;
    }
};