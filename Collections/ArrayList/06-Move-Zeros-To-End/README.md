# Move Zeros To End

## Problem and approach

Track next nonzero position; preserve relative order.

## Complexity

- Time: O(n)
- Auxiliary space: O(1) rearrangement; O(n) including construction

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| Input                 | Expected output       |
| --------------------- | --------------------- |
| `[0,10,0,20,30,0,40]` | `[10,20,30,40,0,0,0]` |
| `[0,0,0,0]`           | `[0,0,0,0]`           |
| `[10,20,30]`          | `[10,20,30]`          |
| `[0,1,0,1,0]`         | `[1,1,0,0,0]`         |
| `[0,-5,0,-10]`        | `[-5,-10,0,0]`        |
| `[0]`                 | `[0]`                 |
| `[]`                  | `[]`                  |

## Commit message

`Practice move zeros to end`

## Sample output — Main.java

```text
Original elements: [0, 10, 0, 20, 30, 0, 40]
Final elements: [10, 20, 30, 40, 0, 0, 0]
```
