# String Practice 04 — Palindrome String

**Status:** Independently completed. **Method:** Two pointers; case-sensitive comparison.

Given a String, check whether it reads the same forward and backward without building a reversed String.

Input: `"abba"` → **Palindrome**.

## Cases

| Input | Expected |
|---|---|
| `madam` | Palindrome |
| `racecar` | Palindrome |
| `abba` | Palindrome |
| `abca` | Not Palindrome |
| `hello` | Not Palindrome |
| `A` | Palindrome |
| `""` | Palindrome |

## Algorithm

Use `left=0` and `right=s.length()-1`. Compare `charAt(left)` and `charAt(right)`. If equal, move both inward; otherwise mark false and break. Print once after the loop.

## Complexity

- **Best time:** O(1), immediate mismatch, empty or single-character String.
- **Worst time:** O(n), scanning towards the middle.
- **Auxiliary space:** O(1) in all cases.

**Learning:** `charAt()` returns primitive `char`, so `==` compares the characters correctly. This differs from comparing boxed `Integer` objects.
