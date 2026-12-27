// Problem: Fizz Buzz
// Approach: Check divisibility by 3 and 5 using if-else.
// Time Complexity: O(n)
// Space Complexity: O(n)


import java.util.*;

class Solution {
    public List<String> fizzBuzz(int n) {

        List<String> ans = new ArrayList<>();

        for(int i = 1; i <= n; i++)
        {
            if(i % 3 == 0 && i % 5 == 0)
            {
                ans.add("FizzBuzz");
            }
            else if(i % 3 == 0)
            {
                ans.add("Fizz");
            }
            else if(i % 5 == 0)
            {
                ans.add("Buzz");
            }
            else
            {
                ans.add(String.valueOf(i));
            }
        }

        return ans;
    }
}
