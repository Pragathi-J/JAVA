# Remove All Occurrences

## Problem and approach

After indexed removal, decrement i to avoid skipping adjacent matches.

## Complexity

- Time: O(n) filtering; O(n²) indexed removal worst case
- Auxiliary space: O(n) including list construction

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| Input                    | Target | Expected result | Removed count |
| ------------------------ | ------ | --------------- | ------------- |
| `[10,20,20,30,20,40,50]` | 20     | `[10,30,40,50]` | 3             |
| `[5,5,5,5]`              | 5      | `[]`            | 4             |
| `[10,20,30]`             | 40     | `[10,20,30]`    | 0             |
| `[1,2,2,2,3]`            | 2      | `[1,3]`         | 3             |
| `[-1,0,-1,2]`            | -1     | `[0,2]`         | 2             |
| `[7]`                    | 7      | `[]`            | 1             |
| `[]`                     | 5      | `[]`            | 0             |

## Commit message

`Practice remove all occurrences`

## Sample output — Main.java

```text
Original elements: [10, 20, 20, 30, 20, 40, 50]
Updated elements: [10, 30, 40, 50]
Removed element count: 3
```

## Sample output — IndexedRemoval.java

```text
Original elements: [10, 20, 20, 30, 20, 40, 50]
Updated elements: [10, 30, 40, 50]
Removed element count: 3
```
