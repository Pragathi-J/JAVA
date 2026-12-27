# Union Preserve Order

## Problem and approach

Preserve first appearance across both arrays.

## Complexity

- Time: O(n+m) expected
- Auxiliary space: O(n+m) worst

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| Array A            | Array B            | Expected result       |
| ------------------ | ------------------ | --------------------- |
| `[30,10,20,30,40]` | `[20,50,10,60,50]` | `[30,10,20,40,50,60]` |
| `[5,3,1]`          | `[1,3,5]`          | `[5,3,1]`             |
| `[5,5,5]`          | `[5,5]`            | `[5]`                 |
| `[3,2,1]`          | `[6,5,4]`          | `[3,2,1,6,5,4]`       |
| `[]`               | `[30,10,20]`       | `[30,10,20]`          |
| `[]`               | `[]`               | `[]`                  |

## Commit message

`Practice union preserve order`

## Sample output — Main.java

```text
Union elements: [30, 10, 20, 40, 50, 60]
Union element count: 6
```
