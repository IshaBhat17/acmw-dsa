// Problem: Group Anagrams
// Link: https://leetcode.com/problems/group-anagrams/
// Approach: We sort each word and use it as a key in the map Words with the same letters get grouped together Finally, we add each group to ans and return it
// Time Complexity: O(n * k log k)
// Space Complexity: O(n * k)

#include <vector>
#include <string>
#include <unordered_map>
#include <algorithm>
using namespace std;

class Solution {
public:
    vector<vector<string>> groupAnagrams(vector<string>& strs) {
        unordered_map<string, vector<string>> mp;

        for (int i = 0; i < strs.size(); i++) {
            string word = strs[i];
            sort(word.begin(), word.end());
            mp[word].push_back(strs[i]);
        }

        vector<vector<string>> ans;

        for (auto group : mp) {
            ans.push_back(group.second);
        }

        return ans;
    }
};