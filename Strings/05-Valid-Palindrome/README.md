# String Practice 05 — Valid Palindrome (LeetCode 125)

**Status:** Completed with guidance; original attempt used `isWhitespace()` and failed to skip punctuation.

## Problem

Check whether a String is a palindrome after ignoring case, whitespace, punctuation and other non-alphanumeric characters. Letters **and digits** count.

Input: `"A man, a plan, a canal: Panama"` → **Palindrome**.

## Cases

| Input | Expected |
|---|---|
| `A man, a plan, a canal: Panama` | Palindrome |
| `race a car` | Not Palindrome |
| `Madam` | Palindrome |
| `No lemon, no melon` | Palindrome |
| `0P` | Not Palindrome |
| `12321` | Palindrome |
| `" "` | Palindrome |
| `""` | Palindrome |
| `"@#$!"` | Palindrome |

## Approach

Use left and right pointers. Skip each character for which `Character.isLetterOrDigit()` is false. When both point to valid characters, compare their lowercase forms, then advance both pointers on a match.

Do **not** pre-create a lowercase copy of the String: transforming each character during comparison avoids O(n) auxiliary memory.

## Mistakes and corrections

- Using `Character.isWhitespace(ch)` only skips whitespace, **not** `,`, `:`, or `!`.
- Setting `isPal = false` without moving either pointer or breaking can create an **infinite loop**. Corrected by skipping invalid characters individually and breaking on mismatch.

## Complexity

**Best time:** O(1) on an immediate mismatch. **Worst time:** O(n). **Auxiliary space:** O(1). Character processing and pointer movement each perform constant work.
