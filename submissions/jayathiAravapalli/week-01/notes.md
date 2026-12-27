# Week 01 Notes

## 1. Fizz Buzz

### Approach
Loop through numbers from 1 to n.
- If a number is divisible by both 3 and 5, add "FizzBuzz".
- Otherwise, if it is divisible by 3, add "Fizz".
- Otherwise, if it is divisible by 5, add "Buzz".
- Otherwise, add the number as a string.

### Complexity
- Time: O(n)
- Space: O(n) for the answer list

## 2. Running Sum of 1D Array

### Approach
Start from the second element. Add the previous running sum to the current element, then return the updated array.

### Complexity
- Time: O(n)
- Extra space: O(1), because the input array is updated

## 3. Reverse String

### Approach
Loop through the first half of the character array. Swap each character with the corresponding character from the end.

### Complexity
- Time: O(n)
- Extra space: O(1)

## 4. Valid Palindrome

### Approach
Convert the string to lowercase and copy only letters and digits into a temporary array. Compare the valid characters from the beginning and end. If any pair differs, return false. Otherwise, return true.

### Complexity
- Time: O(n)
- Space: O(n) for the character arrays

## 5. Max Consecutive Ones

### Approach
Count each group of consecutive ones in a separate position of an array. Whenever a zero appears, move to the next position. Then scan the counts to find the maximum.

### Complexity
- Time: O(n)
- Space: O(n) for the counts array
