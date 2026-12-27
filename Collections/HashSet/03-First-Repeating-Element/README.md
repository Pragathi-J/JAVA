# First Repeating Element

## Problem and approach

Stop at earliest second occurrence; remove unused counters.

## Complexity

- Time: O(1) best; O(n) expected upper bound
- Auxiliary space: O(1) best; O(n) worst

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| Input                 | Expected output      |
| --------------------- | -------------------- |
| `[10,20,30,20,10,40]` | 20                   |
| `[4,5,4,6,5,7]`       | 4                    |
| `[5,5,5,5]`           | 5                    |
| `[1,2,3,4]`           | No repeating element |
| `[-1,0,2,0,-1]`       | 0                    |
| `[7]`                 | No repeating element |
| `[]`                  | No repeating element |

## Commit message

`Practice first repeating element`

## Sample output — Main.java

```text
No repeating element
```
