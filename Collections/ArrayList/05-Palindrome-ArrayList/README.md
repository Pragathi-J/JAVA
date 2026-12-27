# Palindrome ArrayList

## Problem and approach

Use equals() for Integer values, not reference equality; print final result once.

## Complexity

- Time: O(1) best / O(n) worst for comparison; O(n) including construction
- Auxiliary space: O(1) comparison; O(n) including construction

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| Input              | Expected output |
| ------------------ | --------------- |
| `[10,20,30,20,10]` | Palindrome      |
| `[10,20,20,10]`    | Palindrome      |
| `[10,20,30,40]`    | Not Palindrome  |
| `[5,5,5]`          | Palindrome      |
| `[7]`              | Palindrome      |
| `[]`               | Palindrome      |

## Commit message

`Practice palindrome arraylist`

## Sample output — Main.java

```text
Palindrome
```
