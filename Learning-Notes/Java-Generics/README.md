# Java Generics — Lessons Covered

**Status:** Theory studied in the conversation; this is a learning reference, **not** a claim that all practice exercises were independently completed.

## Concepts discussed

- Why generics were introduced: compile-time type safety, less explicit casting, reuse.
- Generic classes: `class Box<T>`, `setValue(T)`, `getValue()`.
- Generic methods: `static <T> void printArray(T[] arr)` and type inference.
- Bounds: `<T extends Number>` and multiple bounds.
- Wildcards: `?`, `? extends T`, `? super T` (PECS: Producer Extends, Consumer Super).
- Why `List<String>` is **not** a subtype of `List<Object>`.
- Type erasure: unbounded `T` erases to `Object`; bounded `T` to its leftmost bound.
- `ArrayList<String>` and `ArrayList<Integer>` have the same runtime `Class` object.
- Restrictions: cannot write `new T()`, cannot normally test `instanceof List<String>`, cannot overload methods with identical erasure.

## Example — generic class

```java
class Box<T> {
    private T value;
    void setValue(T value) { this.value = value; }
    T getValue() { return value; }
}
```

## Example — generic method

```java
static <T> void printArray(T[] arr) {
    for (T element : arr) System.out.println(element);
}
```

Pass reference-type arrays such as `Integer[]` and `String[]`; primitive `int[]` cannot be used with this exact signature.

## Interview reminders

- Generic type parameters are checked at compile time but typically erased in bytecode.
- `List<? extends Number>` is useful for reading Number values; `List<? super Integer>` supports inserting Integer values.
- The generic type system helps prevent `ClassCastException` by flagging incompatible assignments during compilation.

**Pending practice:** implementations of bounded/wildcard utilities, generic type inference, and realistic code examples.
