/*Reverse-string
time complexity=O(n)
loop goes to half of the string and 
using temporary variable it exchanges element at each index*/
class Solution {
    public void reverseString(char[] s) {
        for(int i=0;i<s.length/2;i++){
            char temp=s[i];
            s[i]=s[s.length-i-1];
            s[s.length-i-1]=temp;
        }
    }
}
