# Approach: Frequency counting using dictionary
# Expected Time Complexity: O(n)
# Auxiliary Space Complexity: O(k)

a = [10, 20, 10, 30, 20, 10]
frequency = {}

for num in a:
    count = frequency.get(num, 0)
    count = count + 1
    frequency[num] = count

print(frequency)
