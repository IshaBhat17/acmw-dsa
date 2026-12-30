/*Running-sum-of-1D-array
time complexity=O(n)
Start from the second element add the previous running sum 
to the current element return the array containing the running sums*/
class Solution {
    public int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i] + nums[i - 1];
        }
        return nums;
    }
}
