// Problem: fizz-buzz
// Approach:
/* 
I used a for loop to iterate from 1 to n. For every number, I checked whether it was divisible by both 3 and 5,only 3, or only 5 using the modulo (%) operator.
Based on the condition, I added "FizzBuzz", "Fizz", "Buzz", or the number itself (converted to a String) to an ArrayList.
*/
// Time: O(n)
// Space: O(n) 
class Solution 
{
    public List<String> fizzBuzz(int n)
     {
        List<String> answer = new ArrayList<>();
        for (int i = 1; i <= n; i++)
        {
            if (i % 3 == 0 && i % 5 == 0)
             {
                answer.add("FizzBuzz");
            }
            else if (i % 3 == 0)
            {
                answer.add("Fizz");
            }
            else if (i % 5 == 0) 
            {
                answer.add("Buzz");
            }
            else 
            {
                answer.add(String.valueOf(i));
            }
        }
        return answer;
    }
}
