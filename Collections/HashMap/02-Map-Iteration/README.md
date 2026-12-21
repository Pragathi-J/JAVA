# Iterating Through HashMap

**Difficulty:** Beginner

## Objective

Understand different ways to traverse a HashMap.

## Example Map

{10=3, 20=2, 30=1}

## Method 1 — keySet()

Returns a set containing all keys.

```java
for (int key : frequency.keySet()) {
    System.out.println(key);
}
```

Example output: 10, 20, 30.

## Method 2 — values()

Returns a collection containing all values.

```java
for (int value : frequency.values()) {
    System.out.println(value);
}
```

Example output: 3, 2, 1.

Values can contain duplicates.

## Method 3 — entrySet()

Returns a set of key-value mappings.

```java
for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
    System.out.println(entry.getKey() + ":" + entry.getValue());
}
```

Example output:

10:3

20:2

30:1

## Understanding Map.Entry

Map.Entry represents one key-value mapping in a Map.

It is an interface declared inside the Map interface.

For the mapping 10=3:

- entry.getKey() returns 10.
- entry.getValue() returns 3.

These methods belong to Map.Entry.

## Alternative Using keySet()

```java
for (int key : frequency.keySet()) {
    System.out.println(key + ":" + frequency.get(key));
}
```

This also retrieves both keys and values but requires a separate lookup for each key.

entrySet() directly provides the key-value pair.

## When to Use Which Method?

| Requirement | Method |
|---|---|
| Only keys | keySet() |
| Only values | values() |
| Both keys and values | entrySet() |

## Complexity

For k distinct mappings, iteration generally takes O(k) time for a normally sized HashMap.

More precisely, HashMap iteration depends on its capacity plus the number of mappings.

Building the frequency map takes O(n) expected time and O(k) auxiliary space.

## Important Note

HashMap does not guarantee iteration order.

## Learning Status

Java implementation completed.

Map.Entry, getKey() and getValue() understood through explanation.
