# Basic Operations

## Problem and approach

Use isEmpty() instead of size()==0; rename tree to numbers.

## Complexity

- Time: O(n) expected; clear/iteration depend on capacity
- Auxiliary space: O(k)

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

Run the sample in Main.java; also check empty input, duplicates and boundary values where applicable.

## Commit message

`Practice basic operations`

## Sample output — Main.java

```text
Initial HashSet: [20, 40, 10, 30]
Does 30 exist: true
Does 50 exist: false
After removing 20: [40, 10, 30]
Size: 3
Elements: 
40
10
30
Is empty after clearing: true
```
