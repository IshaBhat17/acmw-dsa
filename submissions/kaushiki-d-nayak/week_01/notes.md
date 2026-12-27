# Week 1 Notes

## What I learned this week

- I had already solved most of these questions on LeetCode, so this week helped me revise them.
- I got more comfortable with the two pointer approach.
- I tried Group Anagrams and Product of Array Except Self for the first time.
- I learned how to group words using an unordered map.
- I also learned how prefix and suffix products work.

## Problem I found hardest

- **Problem:** Product of Array Except Self
- **Where I got stuck:** At first, I used two loops, one inside the other. For each number, I multiplied all the other numbers.
- **What went wrong:** My approach took O(n²) time, and LeetCode gave me a Time Limit Exceeded error.
- **What finally clicked:** I used one loop to multiply the numbers on the left and another to multiply the numbers on the right. This brought the time down to O(n).

## Something I want to revisit

- I want to revisit all five questions and see if I can find more optimal approaches.
- I also want to get better at figuring out how to reduce time and space complexity on my own.