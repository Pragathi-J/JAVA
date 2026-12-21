# Find First Non-Repeating Element

**Difficulty:** Easy to Intermediate

**Concepts:** HashMap, LinkedHashMap, insertion order, boolean flags.

## Problem Statement

Given an integer array, find the first element that occurs exactly once.

The result must respect the original order of the array.

## Example

Input: [40,20,40,30,20,10]

Output: 30

Both 30 and 10 occur once, but 30 appears first.

## Test Cases

| Input | Expected Output |
|---|---|
| [10,20,10,30,20,40,50] | 30 |
| [40,20,40,30,20,10] | 30 |
| [4,5,4,6,5,7] | 6 |
| [5,5,5,5] | No non-repeating element |
| [1,2,3,4] | 1 |
| [7] | 7 |
| [-1,0,-1,2,2] | 0 |
| [] | No non-repeating element |

## Approach 1 — HashMap

1. Traverse the array and count element frequencies.
2. Traverse the original array again.
3. Check whether the frequency of the current element is 1.
4. Print the first matching element and terminate the loop.
5. If no matching element exists, print the appropriate message.

The original array must be traversed again because HashMap does not guarantee insertion order.

## Approach 2 — LinkedHashMap

1. Create a LinkedHashMap.
2. Traverse the array and store element frequencies.
3. Traverse the LinkedHashMap using entrySet().
4. Find the first entry whose value is 1.
5. Print its key and terminate the loop.

LinkedHashMap preserves insertion order by default.

Updating an existing key does not change its original insertion position.

## Dry Run

Input: [40,20,40,30,20,10]

| Key | Frequency | Action |
|---|---:|---|
| 40 | 2 | Skip |
| 20 | 2 | Skip |
| 30 | 1 | Print 30 and break |
| 10 | 1 | Not visited |

## Handling Missing Results

Use a boolean flag:

```java
boolean found = false;
```

Set found to true when a non-repeating element is identified.

After completing the loop:

```java
if (!found) {
    System.out.println("No non-repeating element");
}
```

This also handles empty arrays.

## M021 — Confusing getKey() and getValue()

Incorrect:

```java
System.out.println(entry.getValue());
```

This prints the frequency, which is 1.

Correct:

```java
System.out.println(entry.getKey());
```

This prints the actual non-repeating element.

Remember:

- getKey(): Actual element.
- getValue(): Frequency.

## HashMap vs LinkedHashMap

| Feature | HashMap | LinkedHashMap |
|---|---|---|
| Insertion order | Not guaranteed | Preserved by default |
| Frequency counting | Supported | Supported |
| Expected lookup time | O(1) | O(1) |
| Second search | Original array | Map entries |
| Auxiliary space | O(k) | O(k) |
| Memory overhead | Lower | Higher due to linked entries |

## Complexity

HashMap approach:

- Expected time: O(n)
- Auxiliary space: O(k)

LinkedHashMap approach:

- Expected time: O(n + k), simplified to O(n)
- Auxiliary space: O(k)

Both approaches have the same asymptotic complexity.

LinkedHashMap provides insertion-order traversal but requires additional memory per entry.

## Key Learnings

- Choosing a collection based on requirements.
- Understanding insertion order.
- Using boolean flags for missing results.
- Early loop termination using break.
- Distinguishing keys from values.
- Comparing practical trade-offs between collections.

## Learning Status

HashMap approach: Completed.

LinkedHashMap approach: Implemented with a print-statement correction.

Complexity and collection-selection questions: Pending independent revision.
