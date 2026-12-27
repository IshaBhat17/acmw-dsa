// Problem: Fizz Buzz
// Link:https://leetcode.com/problems/fizz-buzz/
// Approach: Used for loop to traverse from 1 to n and used if-else if-else ladder tp check divisibility by 3 and 5.
// Time Complexity: O(n)
// Space Complexity: O(n)

#include <vector>
#include <string>
using namespace std;

class Solution {
public:
    vector<string> fizzBuzz(int n) {
        vector<string> answer;

        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                answer.push_back("FizzBuzz");
            }
            else if (i % 3 == 0) {
                answer.push_back("Fizz");
            }
            else if (i % 5 == 0) {
                answer.push_back("Buzz");
            }
            else {
                answer.push_back(to_string(i));
            }
        }

        return answer;
    }
};
