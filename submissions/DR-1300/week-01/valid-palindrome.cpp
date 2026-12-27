// Problem: valid-palindrome
// Link: https://leetcode.com/problems/reverse-string/
// Approach: at first, i did think of adding everything that is an alpha numeric value into an array and then checking, but that was a waste of space. so instead i took two pointers, and made it skip every element that wasnt an alnum character and then comparing those.
// Time: O(n)   Space: O(1)

#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    bool isPalindrome(string s) {
        int l = 0;
        int r = s.size() - 1;
        while (l<r) {
            if (!isalnum(s[l])) {
                l++;
                continue;
            }
            if (!isalnum(s[r])) {
                r--;
                continue;
            }
            if (tolower(s[l]) != tolower(s[r])) return false;
            l++;
            r--;
        }
        return true;
    }
};