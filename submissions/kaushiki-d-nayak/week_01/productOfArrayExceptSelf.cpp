// Problem: Product of Array Except Self
// Link: https://leetcode.com/problems/product-of-array-except-self/
// Approach: // Approach: First we go from left to right and store the product of all the numbers before the current index in ans[i] then we go from right to left and multiply ans[i] by the product of all the numbers after the current index this way, we multiply all the numbers except the current one finally, we return ans
// Time Complexity: O(n)
// Extra Space Complexity: O(1)

#include <vector>
using namespace std;

class Solution {
public:
    vector<int> productExceptSelf(vector<int>& nums) {
        int n = nums.size();
        vector<int> ans(n, 1);

        long long left = 1;
        for (int i = 0; i < n; i++) {
            ans[i] = left;
            left *= nums[i];
        }

        long long right = 1;
        for (int i = n - 1; i >= 0; i--) {
            ans[i] *= right;
            right *= nums[i];
        }

        return ans;
    }
};