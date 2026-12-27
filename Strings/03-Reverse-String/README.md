# Reverse String

## Problem and approach

StringBuilder is mutable; append amortized O(1).

## Complexity

- Time: O(n) StringBuilder; O(n²) repeated concatenation
- Auxiliary space: O(n) peak

`n` and `m` are input lengths; `k` is the distinct element count. Hash-based costs assume expected constant-time operations.

## Test cases

| Input           | Expected output |
| --------------- | --------------- |
| `"Programming"` | `"gnimmargorP"` |
| `"Java"`        | `"avaJ"`        |
| `"Hello World"` | `"dlroW olleH"` |
| `"madam"`       | `"madam"`       |
| `"A"`           | `"A"`           |
| `""`            | `""`            |

## Commit message

`Practice reverse string`

## Sample output — Main.java

```text
dlroW olleH
```

## Sample output — StringConcatenation.java

```text
dlroW olleH
```
