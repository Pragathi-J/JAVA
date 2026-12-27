# Basic Operations

## Problem and approach

contains(50), not contains(2). Indexed insertion/removal shifts elements; append amortized O(1).

## Complexity

- Time: Depends on operation
- Auxiliary space: O(n) storage

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| Step | Operation                        | Expected result       |
| ---- | -------------------------------- | --------------------- |
| 1    | Add 10, 20, 30, 20, 40           | `[10,20,30,20,40]`    |
| 2    | Get element at index 2           | `30`                  |
| 3    | Update element at index 1 to 25  | `[10,25,30,20,40]`    |
| 4    | Insert 15 at index 1             | `[10,15,25,30,20,40]` |
| 5    | Check whether 30 exists          | `true`                |
| 6    | Check whether 50 exists          | `false`               |
| 7    | Find index of 30                 | `3`                   |
| 8    | Remove element at index 2        | `[10,15,30,20,40]`    |
| 9    | Print size                       | `5`                   |
| 10   | Traverse using enhanced for loop | `10 15 30 20 40`      |
| 11   | Clear ArrayList                  | `[]`                  |
| 12   | Check whether empty              | `true`                |

## Commit message

`Practice basic operations`

## Sample output — Main.java

```text
Add 10, 20, 30, 20, 40: [10, 20, 30, 20, 40]
Get element at index 2: 30
Update element at index 1 to 25 20 : [10, 25, 30, 20, 40]
Insert 15 at index 1: [10, 15, 25, 30, 20, 40]
Check whether 30 exists: true
Check whether 50 exists: false
Find index of 30: 3
Remove element at index 2: 25:[10, 15, 30, 20, 40]
Print size: 5
Traverse using enhanced for loop 
10
15
30
20
40
Clear ArrayList: []
Check whether empty: true
```
