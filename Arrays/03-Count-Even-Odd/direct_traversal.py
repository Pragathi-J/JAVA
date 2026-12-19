# Approach: Direct element traversal
# Time Complexity: O(n)
# Space Complexity: O(1)

a = [1, 3, 5, 7]
even = 0
odd = 0

for num in a:
    if num % 2 == 0:
        even += 1
    else:
        odd += 1

print(f"Even numbers count: {even}")
print(f"Odd numbers count: {odd}")
