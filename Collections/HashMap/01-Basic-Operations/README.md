# HashMap Basic Operations

**Difficulty:** Beginner

## Objective

Understand and practice frequently used Java HashMap methods through a student marks example.

## Initial Data

| Student | Marks |
|---|---:|
| Rahul | 80 |
| Priya | 90 |
| Sneha | 85 |

## Operations Performed

1. Create a HashMap.
2. Insert three students.
3. Retrieve Priya's marks.
4. Update Rahul's marks to 95.
5. Check whether Sneha exists.
6. Remove Sneha.
7. Retrieve default values.
8. Print the final HashMap and its size.

## HashMap Methods

| Method | Purpose |
|---|---|
| put(key, value) | Insert or update a mapping |
| get(key) | Retrieve the associated value |
| containsKey(key) | Check whether a key exists |
| remove(key) | Remove a mapping |
| size() | Return the number of mappings |
| getOrDefault(key, defaultValue) | Retrieve the value or return a default |

## Understanding getOrDefault()

After removing Sneha, the HashMap contains Rahul and Priya.

| Operation | Returned Value |
|---|---:|
| marks.getOrDefault("Rahul", 0) | 95 |
| marks.getOrDefault("Sneha", 0) | 0 |
| marks.getOrDefault("Sneha", 50) | 50 |
| marks.size() | 2 |

The default value is returned temporarily. It is not stored in the HashMap.

To insert a missing key with a default value:

```java
marks.put("Sneha", marks.getOrDefault("Sneha", 50));
```

## Important Concepts

- HashMap keys are unique.
- Values can be duplicated.
- Updating an existing key does not increase the map size.
- get() returns null when a key is absent.
- getOrDefault() does not modify the map.
- HashMap does not guarantee insertion order.

## Complexity

Basic insertion, retrieval, key checking and removal operations generally take O(1) expected time.

Storing n distinct mappings requires O(n) space.

## Learning Status

Completed Java basic operations independently.

getOrDefault() understood through explanation and examples.
