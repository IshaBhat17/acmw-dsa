//Problem : Remove Duplicates from Sorted Array
//Link : https://leetcode.com/problems/remove-duplicates-from-sorted-array/
// Approach: Use a temporary vector to store distinct elements. For each element in the original array, check whether it is already present in the temporary vector. If not, add it. Finally, copy the distinct elements back into the original vector.
// Time Complexity: O(n^2)
// Space Complexity: O(n)

#include <vector>
using namespace std;

class Solution {
public:
    int removeDuplicates(vector<int>& nums) {
        vector<int> arr;
        int flag=1;
        
        for(int i=0; i<nums.size(); i++)
        {
            flag=1;

            for(int j=0; j<arr.size(); j++)
            {
                if(nums[i]==arr[j])
                {
                    flag=0;
                    break;
                }
            }

            if(flag)
                arr.push_back(nums[i]);
        }

        for(int i=0; i<arr.size(); i++)
            nums[i]=arr[i];
            
        return arr.size();
    }
};
