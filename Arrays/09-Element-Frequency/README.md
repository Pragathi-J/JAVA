# Find Frequency of Each Element

**Difficulty:** Easy

**Concepts:** Arrays, HashMap, Python dictionary, key-value pairs.

## Problem Statement

Given an integer array, count the number of occurrences of every distinct element.

## Example

Input: [10,20,10,30,20,10]

Output: {10=3, 20=2, 30=1}

## Test Cases

| Input | Expected Output |
|---|---|
| [10,20,10,30,20,10] | 10:3, 20:2, 30:1 |
| [5,5,5,5] | 5:4 |
| [1,2,3,4] | 1:1, 2:1, 3:1, 4:1 |
| [-1,-2,-1,0,0] | -1:2, -2:1, 0:2 |
| [7] | 7:1 |
| [] | Empty map |

## Approach 1 — Using containsKey(), get() and put()

For each element:

1. Check whether the element already exists as a key.
2. If it exists, retrieve its existing count and increment it.
3. Otherwise, insert the element with a count of 1.

Java:

```java
if (frequency.containsKey(num)) {
    int count = frequency.get(num);
    frequency.put(num, count + 1);
} else {
    frequency.put(num, 1);
}
```

## Approach 2 — Using getOrDefault()

For each element:

1. Retrieve its existing count using getOrDefault(num, 0).
2. Increment the count.
3. Store the updated count using put().

```java
int count = frequency.getOrDefault(num, 0);
count = count + 1;
frequency.put(num, count);
```

## Approach 3 — Concise Implementation

The same logic can be combined into one statement.

Java:

```java
frequency.put(num, frequency.getOrDefault(num, 0) + 1);
```

Python:

```python
frequency[num] = frequency.get(num, 0) + 1
```

This improves conciseness but does not change the asymptotic complexity.

## Dry Run

| Current Element | Previous Count | Updated Count | Map |
|---|---:|---:|---|
| 10 | 0 | 1 | 10:1 |
| 20 | 0 | 1 | 10:1, 20:1 |
| 10 | 1 | 2 | 10:2, 20:1 |
| 30 | 0 | 1 | 10:2, 20:1, 30:1 |
| 20 | 1 | 2 | 10:2, 20:2, 30:1 |
| 10 | 2 | 3 | 10:3, 20:2, 30:1 |

## Mistakes Made and Corrected

### M018 — Overwriting Frequency Instead of Incrementing

Incorrect:

```java
int count = 0;
for (int num : a) {
    frequency.put(num, count + 1);
}
```

The count remains zero throughout the program. Therefore, every element is assigned a frequency of 1.

HashMap.put() replaces the existing value when the key already exists.

Correction: Retrieve the previous count before incrementing and storing it.

### M019 — Understanding getOrDefault()

Initially, I was confused about whether getOrDefault() inserts the default value into the HashMap.

Example:

```java
marks.getOrDefault("Sneha", 50);
```

If Sneha does not exist, the method returns 50.

However, it does not insert Sneha into the HashMap.

Only put() inserts or updates a mapping.

## Complexity

Let n be the number of array elements and k be the number of distinct elements.

- Expected Time Complexity: O(n)
- Auxiliary Space Complexity: O(k)
- Worst-case Auxiliary Space Complexity: O(n), when every element is distinct.

HashMap operations are assumed to take constant expected time.

## Key Learnings

- HashMap stores key-value pairs.
- Keys are unique, but values can repeat.
- put() inserts or replaces a value.
- getOrDefault() retrieves a value without modifying the map.
- Frequency counting requires retrieving, incrementing and storing the count.
- Additional data structures must be included in auxiliary space complexity.

## Learning Status

Java: Implemented independently after understanding HashMap methods.

Python: Reference implementation provided for later practice.
