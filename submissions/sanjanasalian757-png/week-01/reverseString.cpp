//Problem : Reverse String
//Link : https://leetcode.com/problems/reverse-string/
//Approach : Used two pointers to traverse the array from both sides and used a temp variable to swap the characters
//Time Complexity : O(n)
//Space Complexity : O(1)

#include<vector>
using namespace std;

class Solution {
public:
    void reverseString(vector<char>& s) {
        vector<char> reverse;
        int start = 0;
        int end = s.size()-1;

        while(start<end)
        {
            char temp = s[start];
            s[start] = s[end];
            s[end] = temp;
            
            start++;
            end--;
        }
    }
};
