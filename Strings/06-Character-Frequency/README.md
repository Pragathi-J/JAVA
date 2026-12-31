# String Practice 06 — Character Frequency

**Status:** Independently solved in Java.

Given a String, count occurrences of every character, including spaces and punctuation; comparison is case-sensitive.

Input `programming`: `p=1, r=2, o=1, g=2, a=1, m=2, i=1, n=1`.

## Cases

| Input | Counts |
|---|---|
| `hello` | h=1, e=1, l=2, o=1 |
| `aaaa` | a=4 |
| `abc` | a=1, b=1, c=1 |
| `AaA` | A=2, a=1 |
| `a b` | a=1, space=1, b=1 |
| `""` | Empty map |

## Algorithm

Use `HashMap<Character, Integer>`, `charAt(i)`, `getOrDefault(c,0)` to read the current count, increment and `put(c,count)`. Print using `Map.Entry`, `getKey()` and `getValue()`.

A shorter equivalent is `hs.put(c, hs.getOrDefault(c,0)+1)`. The original explicit three-line counting approach is retained in `Main.java`.

## Complexity

For a String of length n and k distinct characters:

- **Best and worst time:** O(n) expected, for any fixed input length n, since every character must be counted.
- **Space:** O(k); O(1) for one repeated character, O(n) in the worst case under the usual unbounded-alphabet model.
- Empty input runs in constant time, but this does not change best-case asymptotic complexity for arbitrary fixed n.

HashMap iteration order is not guaranteed. Note: Java `char` is a UTF-16 code unit rather than a full Unicode code point.
