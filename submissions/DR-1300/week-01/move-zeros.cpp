// Problem: move-zeros
// Link: https://leetcode.com/problems/move-zeroes/
/*
Approach:
keeping in mind it was supposed to be a space O(1), i tried using two pointers.
one pointer for all the non zero numbers (l), and other iterating point through the array (r).
if a number is non zero (checked with r), i update the lth position in the array to that element, so it will overwrite any zero. this will go on for all non zero elements.
in the end, l will be <= r, so for every element after, i overwrite those elements to 0. this technically moves all zeros to the back
*/
// Time: O(n)   Space: O(1)

#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    void moveZeroes(vector<int>& nums) {
        int l = 0;
        for (int r = 0; r< (nums.size()) ; r++) {
            if (nums[r] != 0) {
                nums[l] = nums[r];
                l++;
            }
        }
        for (int i = l; i<(nums.size()); i++) nums[i] = 0;
    }
};