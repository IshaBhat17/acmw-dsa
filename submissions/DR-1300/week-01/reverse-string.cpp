// Problem: reverse-string
// Link: https://leetcode.com/problems/reverse-string/
// Approach: start from 0th index and go till half of the array. use the "temp" swapping technique to swap the ith element and the (n-i-1)th element
// Time: O(n)   Space: O(1)

#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    void reverseString(vector<char>& s) {
       int n = s.size();
       for (int i = 0; i<(n/2); i++) {
        char temp = s[i];
        s[i] = s[n-1-i];
        s[n-1-i] = temp;
       };
    }
};