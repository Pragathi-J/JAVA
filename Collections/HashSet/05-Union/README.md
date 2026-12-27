# Union

## Problem and approach

add() already inserts; redundant second add does not change Big O.

## Complexity

- Time: O(n+m) expected
- Auxiliary space: O(n+m) worst

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| Array A      | Array B      | Expected result    |
| ------------ | ------------ | ------------------ |
| `[10,20,30]` | `[30,40,50]` | `[10,20,30,40,50]` |
| `[1,2,3]`    | `[4,5,6]`    | `[1,2,3,4,5,6]`    |
| `[1,2,3]`    | `[1,2,3]`    | `[1,2,3]`          |
| `[5,5,5]`    | `[5,5]`      | `[5]`              |
| `[-1,0,2]`   | `[0,-1,5]`   | `[-1,0,2,5]`       |
| `[]`         | `[1,2,3]`    | `[1,2,3]`          |
| `[]`         | `[]`         | `[]`               |

## Commit message

`Practice union`

## Sample output — Main.java

```text
Union elements: [50, 20, 70, 40, 10, 60, 30]
Union element count: 7
```
