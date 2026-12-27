// Problem: Product of Array Except Self
// Link: https://leetcode.com/problems/product-of-array-except-self/description/
// Approach: prefix products left-to-right in output array, then multiply by suffix product right-to-left
// Time: O(n)   Space: O(1)
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        // Fill with prefix products
        answer[0] = 1;
        for (int i = 1; i < n; i++) {
            answer[i] = answer[i - 1] * nums[i - 1];
        }

        // Multiply by suffix products on the fly
        int right = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= right;
            right *= nums[i];
        }

        return answer;
    }
}
