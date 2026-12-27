# Learning update

LinkedHashMap complexity questions answered correctly: expected O(n) time, O(k) auxiliary space (O(n) worst case), insertion order preserved.

## Mistake tracker

| ID | Topic | Correction |
|---|---|---|
| M022 | TreeSet instead of HashSet | Choose based on ordering and insertion cost |
| M023 | Collection space ignored | Count stored distinct elements |
| M024 | Intersection using add | Use contains and separate result set |
| M025 | Two independent input lengths | Separate loops add n+m; nested loops multiply |
| M026 | Redundant add | add already inserts |
| M027 | ArrayList contains wrong argument | Check 50, not 2 |
| M028 | Removing adjacent list elements | Decrement index after removal |
| M029 | Integer comparison | Use equals |
| M030 | Two Sum map orientation | Value as key, index as value |
| M031 | Missing number overflow | Use long for both sums |
| M032 | String split and replace | Correct delimiter; use returned string |
| M033 | String concatenation complexity | Use StringBuilder for linear reversal |

## Pending

String Practice 04: palindrome using two pointers. Python collections practice remains pending. Guided solutions are not independent mastery.
