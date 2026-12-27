// Problem: group-anagrams
// Link: https://leetcode.com/problems/group-anagrams/
/*
Approach: this was an interesting one
i thought of going through every element, but then i had to sit and think cuz the way the outputs were shown in the examples didnt match
instead, i came up with this solution
for each element, i checked an unordered_map ( or dictionary, thats what they called it in my days with python ) and i added every string that had the key as their sorted string. 
then in an ans vector, i pushed all the values of the keys in the map.
*/
// Time: O(n klogk)   Space: O(n*k)

#include <bits/stdc++.h>
using namespace std;

class Solution {
public:
    vector<vector<string>> groupAnagrams(vector<string>& strs) {
        vector<vector<string>> ans;
        int n = strs.size();
        unordered_map<string, vector<string>> p;
        for (int i = 0; i< n; i++) {
            string s = strs[i];
            sort(strs[i].begin(), strs[i].end());
            p[strs[i]].push_back(s);
        }

        for (auto& [key, group] : p) {
            ans.push_back(group); // had to learn what this was, very useful ngl
        }
        return ans;
    }
};