class Solution(object):

  def isPalindrome(self, s):
    cleaned = []
    for i in range(len(s) - 1, -1, -1): 
      ch = s[i]
      if ch.isalnum():  
        cleaned.append(ch.lower())

    forward = cleaned[::-1]
    return cleaned == forward
        
        