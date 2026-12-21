# Approach: Square-root optimization using boolean flag
# Best-case Time Complexity: O(1)
# Worst-case Time Complexity: O(sqrt(n))
# Auxiliary Space Complexity: O(1)

a = 97
is_prime = True
i = 2

if a > 1:
    while i * i <= a:
        if a % i == 0:
            is_prime = False
            break
        i += 1

    if not is_prime:
        print("Not Prime")
    else:
        print("Prime")
else:
    print("Not Prime")
