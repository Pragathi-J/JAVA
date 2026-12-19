# Approach 1: Direct element traversal
# Time Complexity: O(n)
# Space Complexity: O(1)

a = [15, -28, 12, 45, -7, 32, 19]
large = a[0]

for num in a:
    if num > large:
        large = num

print(f"Largest element: {large}")


# Approach 2: Index-based traversal using range()
# Time Complexity: O(n)
# Space Complexity: O(1)

a = [15, -28, 12, 45, -7, 32, 19]
large = a[0]

for i in range(1, len(a)):
    if a[i] > large:
        large = a[i]

print(f"Largest element: {large}")
