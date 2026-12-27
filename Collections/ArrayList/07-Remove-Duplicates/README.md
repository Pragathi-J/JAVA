# Remove Duplicates

## Problem and approach

HashSet tracks seen values; ArrayList preserves order.

## Complexity

- Time: O(n) expected
- Auxiliary space: O(n)

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| Input                       | Expected result    | Duplicates |
| --------------------------- | ------------------ | ---------- |
| `[30,10,20,10,30,40,20,50]` | `[30,10,20,40,50]` | 3          |
| `[5,5,5,5]`                 | `[5]`              | 3          |
| `[10,20,30]`                | `[10,20,30]`       | 0          |
| `[0,-1,0,-1]`               | `[0,-1]`           | 2          |
| `[7]`                       | `[7]`              | 0          |
| `[]`                        | `[]`               | 0          |

## Commit message

`Practice remove duplicates`

## Sample output — Main.java

```text
Original elements: [30, 10, 20, 10, 30, 40, 20, 50]
Unique elements: [30, 10, 20, 40, 50]
Duplicate count: 3
```
