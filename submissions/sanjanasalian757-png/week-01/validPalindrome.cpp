//Problem : Valid Palindrome
//Link : https://leetcode.com/problems/valid-palindrome/
//Approach : Used two pointers to compare characters from both the ends, skipped non-alphanumeric characters, converted the characters to lowercase before comparison
//Time Complexity : O(n)
//Space Complexity : O(1)

#include <string>
#include <cctype>
using namespace std;

class Solution {
public:
    bool isPalindrome(string s) {
        int start = 0;
        int end = s.length()-1;

        while(start<end)
        {
            if(!isalnum(s[start]))
                start++;

            else if(!isalnum(s[end]))
                end--;

            else if(tolower(s[start])!=tolower(s[end]))
                return false;

            else
            {
                start++;
                end--;
            }
        }
        return true;
    }
};
