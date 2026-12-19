# Approach 1: Direct element traversal
# Time Complexity: O(n)
# Space Complexity: O(1)

a = [15, -28, 12, 45, -7, 32, 19]
small = a[0]

for num in a:
    if num < small:
        small = num

print(f"Smallest element: {small}")


# Approach 2: Index-based traversal using range()
# Time Complexity: O(n)
# Space Complexity: O(1)

a = [15, -28, 12, 45, -7, 32, 19]
small = a[0]

for i in range(1, len(a)):
    if a[i] < small:
        small = a[i]

print(f"Smallest element: {small}")
