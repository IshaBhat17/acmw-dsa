/* Fizz-buzz
time complexity=O(n)
Loop through the numbers from 1 to n. For each number:
- Add "FizzBuzz" if it’s divisible by both 3 and 5.
- Otherwise, add "Fizz" for multiples of 3 or "Buzz" for multiples of 5.
- If neither condition applies, add the number as a string.
Return the completed list.
*/
class Solution {
    public List<String> fizzBuzz(int n) {
        List<String> answer = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) {
                answer.add("FizzBuzz");
            } else if (i % 3 == 0) {
                answer.add("Fizz");
            } else if (i % 5 == 0) {
                answer.add("Buzz");
            } else {
                answer.add(String.valueOf(i));
            }
        }

        return answer;
    }
}
