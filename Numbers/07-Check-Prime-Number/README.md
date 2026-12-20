# Check Prime Number

**Difficulty:** Easy to Intermediate

## Problem Statement

Given an integer, determine whether it is a prime number.

A prime number is an integer greater than 1 that has exactly two positive factors: 1 and itself.

## Examples

**Input:** 97

**Output:** Prime

**Input:** 143

**Output:** Not Prime

## Requirements

- Implement in Java and Python.
- Do not use built-in prime-checking functions.
- Handle zero, one and negative numbers.
- Avoid unnecessary iterations wherever possible.
- Calculate best-case, worst-case and auxiliary space complexity.

## Test Cases

| Input | Expected Output |
|---|---|
| 7 | Prime |
| 12 | Not Prime |
| 17 | Prime |
| 2 | Prime |
| 1 | Not Prime |
| 0 | Not Prime |
| -5 | Not Prime |
| 49 | Not Prime |
| 97 | Prime |
| 121 | Not Prime |
| 143 | Not Prime |
| 169 | Not Prime |
| 221 | Not Prime |
| 289 | Not Prime |

## Approach 1 — Trial Division Using Counter and Break

1. Initialize count to zero.
2. Check whether the input is greater than 1.
3. Iterate through potential divisors from 2 to n - 1.
4. Check whether the remainder is zero.
5. If a divisor is found, increment count and terminate the loop using break.
6. If count is greater than or equal to 1, the number is not prime.
7. Otherwise, the number is prime.
8. Numbers less than or equal to 1 are not prime.

## Dry Run

Input: 143

| Divisor | Remainder | Action |
|---:|---:|---|
| 2 | 1 | Continue |
| 3 | 2 | Continue |
| 4 | 3 | Continue |
| 5 | 3 | Continue |
| 6 | 5 | Continue |
| 7 | 3 | Continue |
| 8 | 7 | Continue |
| 9 | 8 | Continue |
| 10 | 3 | Continue |
| 11 | 0 | Increment count and break |

Final count: 1

Output: Not Prime

## Key Learnings

- A prime number must be greater than 1.
- The modulo operator checks divisibility.
- Hardcoded conditions cannot replace a generalized algorithm.
- The break statement terminates a loop immediately.
- There is no need to continue checking after finding a divisor.
- Python range(2, a) generates values from 2 to a - 1.
- Edge cases must be handled explicitly.
- Correctness comes before optimization.

## Mistakes Made and Corrected

### M013 — Hardcoded conditions instead of a generalized algorithm

My initial approach checked divisibility only by 2, 3, 5 and 7.

This approach incorrectly identified numbers such as 121, 143 and 169 as prime.

For example:

121 = 11 × 11

The original algorithm never checked divisibility by 11.

Correction: Use a loop to check all potential divisors.

### M014 — Incorrect edge-case handling

Initially, the Java program printed Prime for numbers less than or equal to 1.

Correction: Print Not Prime in the outer else block.

### M015 — Incorrect Python range syntax

Incorrect:

`for i in (2, a):`

This creates a tuple containing only two values.

Correct:

`for i in range(2, a):`

This generates all potential divisors from 2 to a - 1.

### Early Loop Termination

Initially, the program continued checking divisors even after finding one.

Correction: Use break immediately after incrementing count.

## Integer Counter vs Boolean Flag

| Aspect | Integer Counter | Boolean Flag |
|---|---|---|
| Variable | count | isPrime |
| Purpose | Count occurrences | Represent a condition |
| Values in this algorithm | 0 or 1 | true or false |
| Time Complexity | O(n) | O(n) |
| Auxiliary Space | O(1) | O(1) |

A boolean is more expressive when the requirement is to represent whether a condition is true or false.

Using a boolean instead of an integer does not improve the asymptotic time or space complexity.

## Complexity

### Best-case Time Complexity: O(1)

When the number is divisible by 2, the loop terminates immediately.

Numbers less than or equal to 1 also require constant time.

### Worst-case Time Complexity: O(n)

When the input is prime, all potential divisors from 2 to n - 1 are checked.

### Auxiliary Space Complexity: O(1)

The algorithm uses a constant number of additional variables under standard interview arithmetic assumptions.

## Approach 2 — Square Root Optimization

Status: Pending implementation.

The algorithm can be optimized by checking potential divisors only up to the square root of the input number.

Every composite number has at least one factor less than or equal to its square root.

Target worst-case time complexity: O(√n).

Target auxiliary space complexity: O(1).

## Important Interview Takeaway

A correct O(n) algorithm is better than an incorrect O(1) algorithm. Establish correctness before attempting optimization.
