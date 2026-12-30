// Problem: Fizz Buzz
// Link: https://leetcode.com/problems/fizz-buzz/
// Approach: Check divisibility by 3 and 5 using if-else.
// Time: O(n)  Space: O(1) auxiliary

import java.util.Arrays;
import java.util.List;

class Solution {
    public List<String> fizzBuzz(int n) {
        String[] arr = new String[n];

        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0)
                arr[i - 1] = "FizzBuzz";
            else if (i % 3 == 0)
                arr[i - 1] = "Fizz";
            else if (i % 5 == 0)
                arr[i - 1] = "Buzz";
            else
                arr[i - 1] = String.valueOf(i);
        }

        return Arrays.asList(arr);
    }
}
