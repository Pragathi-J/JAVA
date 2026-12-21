# Approach: Single traversal using boolean flag
# Time Complexity: O(n)
# Auxiliary Space Complexity: O(1)

a = [5, 5, 3, 5]

if len(a) < 2:
    print("No second-largest element")
else:
    first = a[0]
    second = float("-inf")
    found_second = False

    for num in a:
        if num > first:
            second = first
            first = num
            found_second = True

        elif num < first and (not found_second or num > second):
            second = num
            found_second = True

    if found_second:
        print(f"Second largest element: {second}")
    else:
        print("No second-largest element")
