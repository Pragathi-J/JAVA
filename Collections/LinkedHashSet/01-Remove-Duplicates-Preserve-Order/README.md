# Remove Duplicates Preserve Order

## Problem and approach

Insertion order preserved; include set in auxiliary space.

## Complexity

- Time: O(n) expected
- Auxiliary space: O(k), O(n) worst

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| Input                       | Expected unique elements | Duplicate count |
| --------------------------- | ------------------------ | --------------- |
| `[30,10,40,10,20,30,50,20]` | `[30,10,40,20,50]`       | 3               |
| `[5,5,5,5]`                 | `[5]`                    | 3               |
| `[40,30,20,10]`             | `[40,30,20,10]`          | 0               |
| `[-1,0,-1,2,0]`             | `[-1,0,2]`               | 2               |
| `[7]`                       | `[7]`                    | 0               |
| `[]`                        | `[]`                     | 0               |

## Commit message

`Practice remove duplicates preserve order`

## Sample output — Main.java

```text
Unique elements: [30, 10, 40, 20, 50]
Unique element count: 5
Duplicate element count: 3
```
