// Problem: valid-anagram
// Link: https://leetcode.com/problems/valid-anagram/
/*
Approach:
for this, i use a frequency array to count the number of times a lowercase letter has appeared.
while iterating the first string, i increment each element ( whos index is decided by string[i] - 'a', after all they are just ascii values ) and for the second string i decrement each element.
if they truly are anagrams, then each and every element in the frequency array should come out to zero. so i check for elements which arent.
*/
// Time: O(n)   Space: O(1) (O(26) = O(1))

#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    bool isAnagram(string s, string t) {
        vector<int> arr(26, 0);
        for (int i = 0; i < (s.size()); i++) {
            arr[s[i] - 'a']++;
        }
        for (int i = 0; i < (t.size()) ; i++) {
            arr[t[i] - 'a']--;
        }
        for (int i = 0; i < 26; i++) {
            if (arr[i] != 0) return false;
        }
        return true;
    }
};