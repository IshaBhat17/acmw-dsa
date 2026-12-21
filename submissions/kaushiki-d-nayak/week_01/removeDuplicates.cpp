// Problem: RemoveDuplicates
// Link: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
// Approach:  first we go through the sorted array and skip any repeated nums, when we find a new number we move it to the next pos using j and then update curr , at the end we return j+1 which gives us the total num of unqiue elements
// Time Complexity: O(n)
// Space Complexity: O(1)


#include <vector>
using namespace std;
class Solution {
public:
    int removeDuplicates(vector<int>& nums) {
        int n = nums.size();
        int j=0;
        int curr = nums[j];
        for (int i=1; i<n; i++){
            if (curr == nums[i]){
                continue;
            }
            nums[++j] = nums[i];
            curr = nums[j];
        }
        return j+1;
    }
};