/*valid palindrome
time complexity=O(n)
space complexity=O(n)
first converted string to character array with all lower case letters then created a function 
to delete all non alphanumeric numbers then added all 
remain letters to the new temporary array then checked palindrome 
*/
class Solution {
    public boolean isPalindrome(String s) {
        char arrays[]=s.toLowerCase().toCharArray();
        char temp[]=new char[arrays.length];
        int j=0;
        for(int i=0;i<arrays.length;i++){
            if(isAlphanumeric(arrays[i])){
                temp[j]=arrays[i];
                j++;
            }
        }
        for(int i=0;i<j/2;i++){
            if(temp[i]!=temp[j-i-1]){
                return false;
            }
        }
       return true;
    }
    public boolean isAlphanumeric(char c){
       if(((c>='a')&&(c<='z'))||((c>='0')&&(c<='9'))){
          return true;
       }
       return false;
    }
}
