/* Max consecutive one
time complexity=O(n)
created a temporary array and incrementing the same number
till we encounter any 0 if 0 is the element the we increment index 
final we check all the elements in the temporary array and return maximum element*/
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int arr[]=new int[nums.length];
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                arr[j]++;
            }
            else{
                j++;
            }
        }
        int max=0;
        for(int i=0;i<=j&&i<arr.length;i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
        return max;
    }
}
