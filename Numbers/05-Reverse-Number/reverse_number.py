# Approach: Arithmetic operations using while loop
# Time Complexity: O(log n)
# Auxiliary Space Complexity: O(1)

a = 12345
rem = 0
reverse = 0

while a > 0:
    rem = a % 10
    a = a // 10
    reverse = (reverse * 10) + rem

print(f"{reverse}")
