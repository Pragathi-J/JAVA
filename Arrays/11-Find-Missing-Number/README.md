# Find Missing Number

## Problem and approach

Assumes distinct values from 0 to n with exactly one missing. Use long for both sums.

## Complexity

- Time: O(n) expected with set; O(n) sum approach
- Auxiliary space: O(n) set; O(1) sum

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| Input                 | Expected output |
| --------------------- | --------------- |
| `[3,0,1]`             | 2               |
| `[0,1]`               | 2               |
| `[1,2,3,4]`           | 0               |
| `[9,6,4,2,3,5,7,0,1]` | 8               |
| `[0]`                 | 1               |
| `[1]`                 | 0               |
| `[]`                  | 0               |

## Commit message

`Practice find missing number`

## Sample output — Main.java

```text
Missing number: 0
```

## Sample output — SumApproach.java

```text
Missing number: 8
```
