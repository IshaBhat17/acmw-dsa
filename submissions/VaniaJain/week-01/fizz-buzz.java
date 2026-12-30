// Problem: Fizz Buzz
// Link: https://leetcode.com/problems/fizz-buzz/
// Approach: loop 1..n, check divisibility by 15, 3, 5 in that order
// Time: O(n)   Space: O(1)

class Solution {
    public List<String> fizzBuzz(int n) {
        List<String> ans=new ArrayList<>(n);
        for(int i=0; i<n; i++)
        {
            if((i+1)%15==0)
            ans.add("FizzBuzz");
            else if((i+1)%3==0)
            ans.add("Fizz");
            else if((i+1)%5==0)
            ans.add("Buzz");
            else
            ans.add(String.valueOf(i+1));
        }
        return ans;
    }
}
