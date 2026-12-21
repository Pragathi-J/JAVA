# Find Most Frequent Element

**Difficulty:** Easy

## Problem Statement

Given an integer array, find the element that occurs the maximum number of times.

## Example

Input: [10,20,10,30,20,10,40,50]

Output:

Most frequent element: 10

Frequency: 3

## Approach

1. Build a frequency HashMap.
2. Initialize max to zero.
3. Maintain another variable called element.
4. Traverse the map using entrySet().
5. Whenever a larger frequency is found, update both max and element.
6. Print the result after the loop.

## Important Logic

```java
if (entry.getValue() > max) {
    max = entry.getValue();
    element = entry.getKey();
}
```

## Test Cases

| Input | Element | Frequency |
|---|---|---:|
| [10,20,10,30,20,10] | 10 | 3 |
| [5,5,5,5] | 5 | 4 |
| [1,2,3,4] | Any element | 1 |
| [-1,-1,-2,0] | -1 | 2 |
| [7] | 7 | 1 |
| [] | No elements | N/A |

## M020 — Tracking Frequency Without Tracking the Element

Initially, I used values() to find the maximum frequency.

This successfully identified the maximum count but did not identify the element associated with that count.

Correction: Use entrySet() and maintain both the maximum frequency and its corresponding key.

## Tie Handling

If multiple elements have the same maximum frequency, this implementation returns one of them.

HashMap does not guarantee iteration order, so the returned element is not guaranteed to be the first occurrence in the original array.

## Complexity

- Expected Time Complexity: O(n)
- Auxiliary Space Complexity: O(k)
- Worst-case Auxiliary Space Complexity: O(n)

## Key Learnings

- Tracking multiple related variables.
- Using entrySet() when both key and value are required.
- Applying maximum-element logic to HashMap values.
- Handling empty input and frequency ties.

## Learning Status

Java implementation completed with guidance on tracking the corresponding key.
