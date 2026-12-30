//https://leetcode.com/problems/valid-palindrome/
//Runtime : 0ms

class Solution {
public:
    bool isPalindrome(string s) {
        string t;
        int i = 0;
        while(s[i] != '\0')
        {
            if(isalnum(s[i]))
            {
                t.push_back(tolower(s[i]));
            }
            i++;
        }
        string u = t;
        reverse(t.begin(),t.end());
        if(u == t)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
};
