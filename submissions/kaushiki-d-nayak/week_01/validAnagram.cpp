// Problem: Valid Anagram
// Link: https://leetcode.com/problems/valid-anagram/
// Approach: First, we check if both strings have the same length Then we count each character in s, We go through t and decrease the count for each character if a character is missing, we return false... else we return true
// Time Complexity: O(n)
// Space Complexity: O(1)


#include <string>
#include <vector>
using namespace std;

class Solution {
public:
    bool isAnagram(string s, string t) {
        int len1 = s.length();
        int len2 = t.length();

        if (len1 != len2) return false;

        vector<int> count(26);

        for (char i : s) {
            count[i - 'a']++;
        }

        for (char i : t) {
            if (count[i - 'a'] == 0) return false;
            count[i - 'a']--;
        }

        return true;
    }
};