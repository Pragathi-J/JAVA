# Remove Duplicates

## Problem and approach

TreeSet insertion costs O(log k); HashSet insertion is expected O(1). Count additional occurrences, not distinct repeated values.

## Complexity

- Time: O(n) expected
- Auxiliary space: O(k)

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| Input                       | Unique count | Duplicate count |
| --------------------------- | ------------ | --------------- |
| `[10,20,10,30,20,40,50,40]` | 5            | 3               |
| `[5,5,5,5]`                 | 1            | 3               |
| `[1,2,3,4]`                 | 4            | 0               |
| `[-1,0,-1,0,2]`             | 3            | 2               |
| `[7]`                       | 1            | 0               |
| `[]`                        | 0            | 0               |

## Commit message

`Practice remove duplicates`

## Sample output — Main.java

```text
Unique elements: [50, 20, 40, 10, 30]
Unique element count: 5
Duplicate element count: 3
```
