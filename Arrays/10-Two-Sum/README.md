# Two Sum

## Problem and approach

Check complement before insertion; index approach stores value as key and index as value. Pair printing may repeat value pairs.

## Complexity

- Time: O(n) expected
- Auxiliary space: O(n)

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| Input             | Target | Expected pairs |
| ----------------- | ------ | -------------- |
| `[2,7,11,15,3,6]` | 9      | (2,7), (3,6)   |
| `[1,2,3,4,5]`     | 6      | (2,4), (1,5)   |
| `[5,5]`           | 10     | (5,5)          |
| `[-3,1,4,6]`      | 3      | (-3,6)         |
| `[1,2,3]`         | 10     | No pairs found |
| `[]`              | 5      | No pairs found |

## Commit message

`Practice two sum`

## Sample output — Main.java

```text
Pairs with target sum: 
-3+6=3
```

## Sample output — IndexApproach.java

```text
Indexes: [0, 1]
```
