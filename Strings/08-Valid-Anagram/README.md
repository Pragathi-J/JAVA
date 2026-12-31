# String Practice 08 — Valid Anagram (LeetCode 242)

**Status:** Completed; two-HashMap solution independently implemented and one-HashMap solution corrected with guidance.

## Problem

Check whether two Strings have exactly the same character counts. Case-sensitive; spaces count unless otherwise specified.

| s | t | Expected |
|---|---|---|
| `anagram` | `nagaram` | true |
| `abc` | `acb` | true |
| `abc` | `abd` | false |
| `aabb` | `abab` | true |
| `abc` | `abcd` | false |
| `""` | `""` | true |
| `a` | `b` | false |
| `aab` | `abb` | false |

## Approach 1 — Two HashMaps (`Main.java`)

Check length first. Count the characters in each string using separate `HashMap<Character,Integer>` maps, then compare them using `hs.equals(hs2)`.

`HashMap.equals()` compares mappings, **not insertion order**.

## Approach 2 — One HashMap (`SingleHashMap.java`)

Check length first. Increment counts for every character of s; decrement counts for every character of t. **Every final count must equal zero**.

### Correction

The initial one-map attempt did not correctly validate all remaining counts, leading to false positives such as `abc` versus `abd`. Also, two empty strings are valid anagrams.

Correct check:

```java
for (int count : hs.values()) {
    if (count != 0) {
        isAnagram = false;
        break;
    }
}
```

## Complexity

For n characters per string, k distinct characters across them:

- Expected time: **O(n)** for either method.
- Auxiliary space: **O(k)** (up to O(n)); for fixed-size alphabets, O(1).
- HashMap operations assumed constant expected time.

**Key learning:** HashMap equality, frequency increment/decrement, validate all counts, and handle length mismatch and empty inputs.
