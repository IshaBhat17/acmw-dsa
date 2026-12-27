// Problem: 283. Move Zeroes
// Link: https://leetcode.com/problems/move-zeroes/description/
// Approach: Use two pointers: `insertPos` tracks the next position for a non-zero element, while `i` scans the array.
// Whenever a non-zero element is found at `i`, swap it with `insertPos` (if `i != insertPos`) and increment `insertPos`.
// Time: O(n)   Space: O(1)

class Solution {
    public void moveZeroes(int[] nums) {
        int insertPos = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                if (i != insertPos) {
                    int temp = nums[insertPos];
                    nums[insertPos] = nums[i];
                    nums[i] = temp;
                }
                insertPos++;
            }
        }
    }
}
