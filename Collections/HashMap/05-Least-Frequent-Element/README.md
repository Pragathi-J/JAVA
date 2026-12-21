# Find Least Frequent Element

**Difficulty:** Easy

## Problem Statement

Given an integer array, find the element that occurs the minimum number of times.

## Example

Input: [10,20,10,30,20,10,40,40]

Output:

Least frequent element: 30

Frequency: 1

## Approach

1. Create a frequency HashMap.
2. Count the occurrences of each distinct element.
3. Initialize least to Integer.MAX_VALUE.
4. Maintain a variable to store the corresponding element.
5. Traverse the map using entrySet().
6. Whenever a smaller frequency is found, update least and element.
7. Print the final result.

## Why Integer.MAX_VALUE?

Frequency values are positive integers.

Initializing least to zero would prevent the minimum from being updated because no valid frequency is smaller than zero.

Integer.MAX_VALUE allows the first valid frequency to be selected for normal array inputs.

## Dry Run

| Element | Frequency | Least After Processing |
|---|---:|---:|
| 10 | 3 | 3 |
| 20 | 2 | 2 |
| 30 | 1 | 1 |
| 40 | 2 | 1 |

Final element: 30

Final frequency: 1

The actual HashMap traversal order may differ.

## Test Cases

| Input | Expected Element | Frequency |
|---|---|---:|
| [10,20,10,30,20,10,40,40] | 30 | 1 |
| [5,5,5,5] | 5 | 4 |
| [1,2,3,4] | Any element | 1 |
| [7] | 7 | 1 |
| [-1,-1,-2] | -2 | 1 |
| [] | No elements | N/A |

## Tie Handling

When multiple elements have the same minimum frequency, any one of them may be returned.

## Complexity

- Expected Time Complexity: O(n)
- Auxiliary Space Complexity: O(k)
- Worst-case Auxiliary Space Complexity: O(n)

## Key Learnings

- Applying minimum-element logic to HashMap values.
- Choosing suitable initial values.
- Tracking a key along with its frequency.
- Reusing previously learned algorithms.

## Learning Status

Java implementation completed.
