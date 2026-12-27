// Problem: fizz-buzz
// Link: https://leetcode.com/problems/fizz-buzz/
// Approach: first, check whether the number is divisible by 15, then check whether its divisible by 5 , 3 and if all fail, push the number into the result array.
// Time: O(n)   Space: O(n)

#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    vector<string> fizzBuzz(int n) {
        vector<string> ans;
        for (int i = 1; i<=n; i++) {
            if (i%15 == 0) ans.push_back("FizzBuzz");
            else if (i%5 == 0) ans.push_back("Buzz");
            else if (i%3 == 0) ans.push_back("Fizz");
            else ans.push_back(std::to_string(i)); 
        }
        return ans;
    }
};