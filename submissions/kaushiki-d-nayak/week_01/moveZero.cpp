// Problem: moveZeroes
// Link: https://leetcode.com/problems/move-zeroes/
// Approach: We go through the array and swap every non zero num with the number at pos l, then increase l  '(l=left)' This moves all the zeros to the end of the array
// Time Complexity: O(n)
// Space Complexity: O(1)

#include <vector>
#include <algorithm>
using namespace std;

class Solution {
public:
    void moveZeroes(vector<int>& nums) {
        int l = 0;
        for (int r = 0; r < nums.size(); r++) {
            if (nums[r] != 0) {
                swap(nums[l], nums[r]);
                l++;
            }
        }
    }
};