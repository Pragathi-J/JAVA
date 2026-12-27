# Basic Operations

## Problem and approach

Split on space; print rep, because String is immutable.

## Complexity

- Time: Depends on operation
- Auxiliary space: Depends on operation

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| No. | Operation                                      | Expected result           |
| --- | ---------------------------------------------- | ------------------------- |
| 1   | Find original length                           | 20                        |
| 2   | Remove surrounding spaces and store the result | `"Java Programming"`      |
| 3   | Find updated length                            | 16                        |
| 4   | Get character at index 5                       | `'P'`                     |
| 5   | Convert to uppercase                           | `"JAVA PROGRAMMING"`      |
| 6   | Convert to lowercase                           | `"java programming"`      |
| 7   | Check whether `"Java"` exists                  | true                      |
| 8   | Check whether `"Python"` exists                | false                     |
| 9   | Find first index of `'a'`                      | 1                         |
| 10  | Find last index of `'a'`                       | 10                        |
| 11  | Extract `"Java"`                               | `"Java"`                  |
| 12  | Extract `"Programming"`                        | `"Programming"`           |
| 13  | Replace `"Java"` with `"Python"`               | `"Python Programming"`    |
| 14  | Split into words                               | `["Java", "Programming"]` |
| 15  | Traverse and print each character              | One character per line    |

## Commit message

`Practice basic operations`

## Sample output — Main.java

```text
20
Java Programming
16
P
JAVA PROGRAMMING
java programming
true
false
1
10
Java
Programming
[Java, Programming]
Python Programming
J
a
v
a
 
P
r
o
g
r
a
m
m
i
n
g
```
