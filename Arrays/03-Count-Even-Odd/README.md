# Count Even and Odd Numbers

## Problem Statement

Given an array of integers, count the number of even and odd elements using loops and conditional statements.

## Example

**Input:** `[1, 3, 5, 7]`

**Output:**

Even numbers count: 0

Odd numbers count: 4

## Test Cases

| Input | Even Count | Odd Count |
|---|---:|---:|
| [1, 3, 5, 7] | 0 | 4 |
| [2, 4, 6, 8] | 4 | 0 |
| [1, 2, 3, 4, 5] | 2 | 3 |
| [-2, -3, -4, -5] | 2 | 2 |
| [0] | 1 | 0 |
| [7] | 0 | 1 |
| [] | 0 | 0 |
| [2, 2, 3, 3] | 2 | 2 |

## Approaches Implemented

- Java: Index-based for loop.
- Python: Index-based traversal using range().
- Python: Direct element traversal.

## Key Learnings

- The modulo operator (%) returns the remainder.
- A number is even when its remainder after division by 2 is zero.
- Initialize both counters to zero before starting the loop.
- Use if-else conditions to increment the appropriate counter.
- Zero is an even number.
- Unlike finding the largest or smallest element, counting starts from index 0 because every element must be processed.
- Java uses `even++` or `even += 1`, whereas Python uses `even += 1`.

## Mistake Made and Corrected

Initially, I printed the even counter for both the even and odd results.

Incorrect:

`System.out.println("Odd numbers count: " + even);`

Correct:

`System.out.println("Odd numbers count: " + odd);`

The counting logic was correct. The mistake was using the wrong variable in the print statement.

## Complexity

- Time Complexity: O(n)
- Space Complexity: O(1)
