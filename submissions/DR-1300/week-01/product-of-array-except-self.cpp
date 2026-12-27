// Problem: product-of-array-except-self
// Link: https://leetcode.com/problems/product-of-array-except-self/
/*
for this, i thought of an approach similar to prefix/suffix sum, instead of sum it will be product.
for each element, i created an array which contains the product of the numbers before it, and another array which contains the product of the numbers after it.
at the end, the result array, the ith element will contain the product of the ith element of the first two arrays, this means its the product of all the elements without the ith element of the initial array.
*/
// Time: O(n)   Space: O(n)

#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    vector<int> productExceptSelf(vector<int>& nums) {
        int n = nums.size();
        vector<int> prev(n, 1);
        vector<int> post(n, 1);
        prev[0] = 1;
        post[0] =1;
        for (int i = 1; i<n; i++) {
            prev[i] = prev[i-1]*nums[i-1];
        }
        for (int i = 1; i<n; i++) {
            post[i] = post[i-1] * nums[n-i];
        }

        vector<int> res(n);
        for (int i = 0; i<n; i++) res[i] = prev[i] * post[n-i-1];

        return res;
    }
};