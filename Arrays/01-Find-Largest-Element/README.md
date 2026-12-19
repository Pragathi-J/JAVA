# Find the Largest Element

## Problem Statement

Find the largest element in an array without using built-in `max()` functions or sorting.

## Example

**Input:** `[15, -28, 12, 45, -7, 32, 19]`

**Output:** `Largest element: 45`

## Test Cases

| Input | Expected Output |
|---|---:|
| [15, -28, 12, 45, -7, 32, 19] | 45 |
| [10, 20, 30, 40] | 40 |
| [-10, -5, -20, -3] | -3 |
| [5, 5, 5] | 5 |
| [100] | 100 |

## Approaches Implemented

- Java: Index-based for loop.
- Python: Index-based traversal using range().
- Python: Direct element traversal.

## Key Learnings

- Initialize the largest value with the first element instead of zero.
- Compare each element with the current largest value.
- Update the largest value whenever a greater element is found.
- Starting with index 1 avoids comparing the first element with itself.
- Initializing with zero produces incorrect results for arrays containing only negative numbers.

## Complexity

- Time Complexity: O(n)
- Space Complexity: O(1)

## Assumption

The input array is not empty.
