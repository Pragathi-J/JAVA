# Palindrome Number

**Difficulty:** Easy

## Problem Statement

Given a non-negative integer, determine whether it remains the same when reversed.

## Examples

**Input:** 12321

**Output:** Palindrome

**Input:** 12345

**Output:** Not a palindrome

## Requirements

- Implement in Java and Python.
- Do not convert the number into a string.
- Do not use arrays or lists.
- Do not use built-in reversing functions.
- Calculate time and auxiliary space complexity.

## Test Cases

| Input | Reversed Number | Expected Output |
|---|---:|---|
| 12321 | 12321 | Palindrome |
| 12345 | 54321 | Not a palindrome |
| 1221 | 1221 | Palindrome |
| 1001 | 1001 | Palindrome |
| 120 | 21 | Not a palindrome |
| 7 | 7 | Palindrome |
| 0 | 0 | Palindrome |

## Approach

1. Store the original number in a separate variable.
2. Initialize the reversed number to zero.
3. Extract each digit using the modulo operator.
4. Remove each digit using integer division.
5. Construct the reversed number.
6. Compare the reversed number with the original number.
7. If both are equal, the number is a palindrome.

## Key Learnings

- Reuse the reverse-number algorithm to solve a new problem.
- Preserve the original input before modifying it.
- Use arithmetic operations instead of string manipulation.
- Use conditional statements to determine the final result.
- Adding a single comparison after a loop does not change the overall time complexity.

## Mistakes Made and Corrected

### M012 — Forgetting to preserve the original input

Initially, I forgot to store the original number before modifying it inside the while loop.

Correction:

Java: `int original = a;`

Python: `original = a`

Without preserving the original value, the working variable becomes zero after the loop, making the final comparison incorrect.

I referred to Google to understand this missing step.

### M009 — Incorrect auxiliary space complexity

Initially, I considered auxiliary space complexity to be O(n).

However, the program uses only a constant number of variables regardless of the input size.

Correct auxiliary space complexity: O(1).

### M011 — Incorrect time complexity

Each iteration removes one digit by dividing the number by 10.

Correct time complexity: O(log n), where n is the numerical input value.

## Complexity

- Time Complexity: O(log n), or O(d) for d digits.
- Auxiliary Space Complexity: O(1).

These complexities assume standard constant-time arithmetic operations.

## Important Interview Takeaway

Whenever an algorithm modifies its input, check whether the original value will be required later.

## Assumptions

- Input is a non-negative integer.
- Java integer overflow is outside the current exercise scope.
