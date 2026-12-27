# Problem: valid anagram
# Link: https://leetcode.com/problems/valid-anagram/
# Approach: use the Counter class to count the frequency of each character in both strings and compare the counts.
# Time: O(n)   Space: O(1)

from collections import Counter

class Solution(object):
    def isAnagram(self, s, t):
        if len(s) != len(t):
            return False
        return Counter(s) == Counter(t)

