# Approach: Reverse and compare with original number
# Time Complexity: O(log n)
# Auxiliary Space Complexity: O(1)

a = 12345
original = a
rem = 0
reverse = 0

while a > 0:
    rem = a % 10
    a = a // 10
    reverse = (reverse * 10) + rem

if reverse == original:
    print("Palindrome")
else:
    print("Not a palindrome")
