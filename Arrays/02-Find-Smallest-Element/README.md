# Find the Smallest Element

## Problem Statement

Find the smallest element in an array without using built-in `min()` functions or sorting.

## Example

**Input:** `[15, -28, 12, 45, -7, 32, 19]`

**Output:** `Smallest element: -28`

## Test Cases

| Input | Expected Output |
|---|---:|
| [15, -28, 12, 45, -7, 32, 19] | -28 |
| [10, 20, 30, 40] | 10 |
| [-10, -5, -20, -3] | -20 |
| [5, 5, 5] | 5 |
| [100] | 100 |

## Approaches Implemented

- Java: Index-based for loop.
- Python: Index-based traversal using range().
- Python: Direct element traversal.

## Key Learnings

- Initialize the smallest value with the first element instead of zero.
- Compare each element with the current smallest value.
- Update the smallest value whenever a smaller element is found.
- Understand the difference between index-based and direct element traversal.

## Complexity

- Time Complexity: O(n)
- Space Complexity: O(1)

## Assumption

The input array is not empty.
