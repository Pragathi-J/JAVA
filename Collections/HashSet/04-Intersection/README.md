# Intersection

## Problem and approach

Use contains(), not add(), to avoid modifying membership; separate result set prevents duplicate outputs. Maximum result min(n,m).

## Complexity

- Time: O(n+m) expected
- Auxiliary space: O(n) worst

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| Array A            | Array B            | Expected result |
| ------------------ | ------------------ | --------------- |
| `[10,20,30,40,50]` | `[30,40,50,60,70]` | `[30,40,50]`    |
| `[1,2,3]`          | `[4,5,6]`          | `[]`            |
| `[1,2,3]`          | `[1,2,3]`          | `[1,2,3]`       |
| `[10,10,20,30]`    | `[10,10,30,30]`    | `[10,30]`       |
| `[-1,0,2]`         | `[0,-1,5]`         | `[-1,0]`        |
| `[]`               | `[1,2,3]`          | `[]`            |
| `[]`               | `[]`               | `[]`            |

## Commit message

`Practice intersection`

## Sample output — Main.java

```text
Common elements: [50, 40, 30]
Common element count: 3
```
