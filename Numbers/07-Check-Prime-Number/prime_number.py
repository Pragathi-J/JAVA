# Approach: Trial division with early termination
# Best-case Time Complexity: O(1)
# Worst-case Time Complexity: O(n)
# Auxiliary Space Complexity: O(1)

a = 0
count = 0

if a > 1:
    for i in range(2, a):
        if a % i == 0:
            count += 1
            break

    if count >= 1:
        print("Not Prime")
    else:
        print("Prime")
else:
    print("Not Prime")
