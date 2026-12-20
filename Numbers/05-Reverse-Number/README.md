# Reverse a Number

**Difficulty:** Easy

## Problem Statement

Given a non-negative integer, reverse its digits using arithmetic operations.

## Example

**Input:** 12345

**Output:** 54321

## Requirements

- Implement in Java and Python.
- Use a while loop.
- Do not convert the number into a string.
- Do not use arrays or lists.
- Do not use built-in reversing functions.

## Test Cases

| Input | Expected Output |
|---|---:|
| 12345 | 54321 |
| 9876 | 6789 |
| 1200 | 21 |
| 1001 | 1001 |
| 7 | 7 |
| 0 | 0 |

## Approach

1. Initialize the reversed number to zero.
2. Extract the last digit using the modulo operator.
3. Remove the last digit using integer division.
4. Multiply the reversed number by 10 and add the extracted digit.
5. Repeat until the original working number becomes zero.

## Dry Run

| Iteration | a before | rem | a after | reverse |
|---|---:|---:|---:|---:|
| Initial | 12345 | 0 | 12345 | 0 |
| 1 | 12345 | 5 | 1234 | 5 |
| 2 | 1234 | 4 | 123 | 54 |
| 3 | 123 | 3 | 12 | 543 |
| 4 | 12 | 2 | 1 | 5432 |
| 5 | 1 | 1 | 0 | 54321 |

## Key Learnings

- `a % 10` extracts the last digit.
- Java uses `/` for integer division when both operands are integers.
- Python uses `//` for integer division.
- Multiplying by 10 shifts the existing digits one decimal place to the left.
- Adding the remainder appends the next digit.
- A while loop is useful when execution depends on a condition.

## Mistakes Made and Corrected

### M010 — Incorrect loop continuation condition

Incorrect:

`while (a <= 0)`

Correct:

`while (a > 0)`

The original condition was false for a positive input, so the loop never executed and the output remained zero.

### M011 — Identifying logarithmic time complexity

Initially, I considered the time complexity to be O(n).

Each iteration divides the input number by 10, reducing the number of digits by one.

Therefore, the time complexity is O(log n), where n is the numerical input value, or O(d), where d is the number of digits.

## Debugging Technique

Add a temporary print statement inside the loop to verify whether the loop is executing.

## Complexity

- Time Complexity: O(log n), or O(d) for d digits.
- Auxiliary Space Complexity: O(1).

The algorithm uses a constant number of additional variables under the standard interview arithmetic assumptions.

## Assumptions

- Input is a non-negative integer.
- Java integer overflow is outside the current exercise scope.
