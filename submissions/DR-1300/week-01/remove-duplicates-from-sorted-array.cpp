// Problem: remove-duplicates-from-sorted-array
// Link: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
/*
Approach:
i start from the second element this time, as the first element is left untouched.
l is to keep track of the next place to put the element while r is the iterating element.
so, the condition of changing the element is if the rth element is not equal to the (l-1)th element. 
at the end, l will be the index after the last unique element
*/
// Time: O(n)   Space: O(1)

#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    int removeDuplicates(vector<int>& nums) {
        if (nums.empty()) return 0;
        int l = 1;
        int r = 1;
        while (r< nums.size()) {
            while(r < nums.size() && (nums[r]==nums[l-1])) r++;
            if (r < nums.size()) {
                nums[l] = nums[r];
                l++;
                r++;
            }
        }
        return l;
    }
};