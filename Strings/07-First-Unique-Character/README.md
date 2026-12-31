# String Practice 07 — First Unique Character (LeetCode 387)

**Status:** Independently solved; small index lookup optimization applied.

## Problem

Find the index of the first character occurring exactly once. Return -1 if none exists.

| Input | Output |
|---|---:|
| `leetcode` | 0 |
| `loveleetcode` | 2 |
| `aabb` | -1 |
| `programming` | 0 |
| `a` | 0 |
| `""` | -1 |

## Algorithm

1. Count characters with a `HashMap<Character,Integer>`.
2. Traverse the original String from the beginning.
3. At the first position whose character frequency equals 1, return/print that **index**.
4. If no such character exists, print -1.

## Optimization learned

Original code used `s.indexOf(c)` inside the second loop. That call searches the string again unnecessarily. The current loop variable `i` **already is the required index**. Use `i`.

## Complexity

Two sequential passes: **O(n)** expected time; **O(k)** auxiliary space for k distinct characters, worst O(n). Best time O(n) for a fixed-size string using this complete-counting implementation; the map must always be constructed first.

This is the String counterpart of the first non-repeating array-element HashMap exercise.
