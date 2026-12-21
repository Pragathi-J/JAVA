# Find Second-Largest Distinct Element

**Difficulty:** Easy to Intermediate

## Problem Statement

Given an integer array, find its second-largest distinct element without sorting.

## Example

Input: [15, 28, 12, 45, 7, 32, 19]

Output: Second largest element: 32

## Requirements

- Implement in Java and Python.
- Do not use sorting or built-in max functions.
- Do not use additional arrays.
- Handle duplicate values, negative numbers and zero.
- Handle empty arrays and arrays containing only one distinct element.
- Aim for a single traversal.

## Test Cases

| Input | Expected Output |
|---|---|
| [15,28,12,45,7,32,19] | 32 |
| [10,40,20,40,30] | 30 |
| [10,20,30,40] | 30 |
| [40,30,20,10] | 30 |
| [-10,-5,-20,-3] | -5 |
| [-10,-5,0] | -5 |
| [5,5,3,5] | 3 |
| [5,5,5,5] | No second-largest element |
| [10] | No second-largest element |
| [10,20] | 10 |
| [] | No second-largest element |
| [0,-2147483648] | -2147483648 |

## Approach 1 — Two Traversals

1. Find the largest element during the first traversal.
2. Find the largest element strictly smaller than the largest during the second traversal.
3. Use a boolean flag to track whether a valid candidate exists.
4. Print the result after completing the search.

Time Complexity: O(n)

Auxiliary Space Complexity: O(1)

## Approach 2 — Single Traversal

Maintain three variables:

- first: Largest element encountered.
- second: Second-largest distinct element encountered.
- foundSecond: Whether a valid second-largest element exists.

Whenever a new largest element is found, preserve the previous largest as the second largest before updating first.

Otherwise, update second if the current element is smaller than first and is either the first valid candidate or a better candidate.

## Dry Run

Input: [5,3,4,2,5]

| num | first | second | foundSecond |
|---|---:|---|---|
| 5 | 5 | MIN_VALUE | false |
| 3 | 5 | 3 | true |
| 4 | 5 | 4 | true |
| 2 | 5 | 4 | true |
| 5 | 5 | 4 | true |

Output: 4

## Mistakes Made and Corrected

### Incorrect Second-Largest Initialization

Initially, both first and second were initialized to a[0].

For descending arrays such as [40,30,20,10], second was incorrectly initialized to the largest value and never updated.

Correction: Track whether a valid second-largest candidate has been found.

### Unnecessarily Excluding Zero

The original condition excluded zero from consideration.

Zero is a valid integer and can be the largest or second-largest element.

### M017 — Incorrect Variable Assignment Order

Incorrect:

`first = num;`

`second = first;`

Correct:

`second = first;`

`first = num;`

The previous largest must be preserved before updating first.

### Handling Arrays Without a Second-Largest Element

An array such as [5,5,5,5] does not contain a second-largest distinct element.

Use foundSecond to track whether a valid candidate exists.

Checking only Integer.MIN_VALUE is insufficient because it can itself be a valid array element.

## Understanding AND vs OR

Condition:

`num < first && (!foundSecond || num > second)`

The current number must be smaller than first.

Additionally, either:

- A valid second-largest element has not yet been found.
- The current number is greater than the existing second-largest element.

OR is necessary because either situation is sufficient.

Using AND would prevent second from being updated after foundSecond becomes true.

## Why Print Outside the Loop?

Inside the loop, collect information and update variables.

Outside the loop, make the final decision.

Printing inside the loop could produce premature or repeated results.

## Two Traversals vs Single Traversal

| Aspect | Two Traversals | Single Traversal |
|---|---|---|
| Array visits | 2n | n |
| Time Complexity | O(n) | O(n) |
| Auxiliary Space | O(1) | O(1) |

Big O ignores constant multipliers.

A single traversal avoids revisiting the array, although it is not guaranteed to execute exactly twice as fast.

## Complexity

- Time Complexity: O(n)
- Auxiliary Space Complexity: O(1)

## Key Learnings

- Single-pass algorithms.
- Boolean flags for tracking valid results.
- Correct variable assignment order.
- Handling duplicate values.
- Logical AND and OR operators.
- Difference between asymptotic complexity and practical performance.

## Learning Status

Java: Understood with guidance.

Python: Equivalent implementation provided for practice.
