# Find Duplicate Elements

**Difficulty:** Easy

## Problem Statement

Given an integer array, find all elements that occur more than once and print their frequencies.

## Example

Input: [10,20,10,30,20,10,40,50]

Output:

10:3

20:2

## Approach

1. Create a HashMap to store element frequencies.
2. Traverse the array and update the count of every element.
3. Traverse the HashMap using entrySet().
4. Check whether the frequency is greater than 1.
5. Print the element and its frequency.

## Test Cases

| Input | Expected Output |
|---|---|
| [10,20,10,30,20,10] | 10:3, 20:2 |
| [5,5,5,5] | 5:4 |
| [1,2,3,4] | No duplicate entries printed |
| [-1,-2,-1,0,0] | -1:2, 0:2 |
| [7] | No duplicate entries printed |
| [] | No duplicate entries printed |

## Important Condition

```java
if (entry.getValue() > 1)
```

getValue() represents the frequency.

getKey() represents the actual array element.

## Complexity

- Frequency counting: O(n) expected time.
- Map traversal: O(k) for a normally sized map.
- Overall expected time: O(n).
- Auxiliary space: O(k).
- Worst-case auxiliary space: O(n).

Here, k is the number of distinct elements and k is at most n.

## Key Learnings

- Reusing frequency-counting logic.
- Filtering HashMap entries using conditions.
- Distinguishing keys from values.
- Printing each duplicate element only once.

## Learning Status

Java implementation completed.
