## Approach 2 — Square Root Optimization

**Status:** Implemented with corrections.

Instead of checking every possible divisor from 2 to n - 1, check only until the square root of n.

Every composite number has at least one factor less than or equal to its square root.

Instead of explicitly calculating the square root, use:

`i * i <= a`

### Algorithm

1. Check whether the number is greater than 1.
2. Initialize the boolean flag isPrime to true.
3. Start checking divisors from 2.
4. Continue while i × i is less than or equal to the input.
5. If a divisor is found, set isPrime to false and terminate the loop.
6. Print the result after completing the loop.

### Test Cases

| Input | Expected Output |
|---|---|
| 97 | Prime |
| 49 | Not Prime |
| 121 | Not Prime |
| 143 | Not Prime |
| 2 | Prime |
| 7 | Prime |
| 1 | Not Prime |
| 0 | Not Prime |
| -5 | Not Prime |

### Dry Run

Input: 49

| i | i × i | Remainder | Action |
|---|---:|---:|---|
| 2 | 4 | 1 | Continue |
| 3 | 9 | 1 | Continue |
| 4 | 16 | 1 | Continue |
| 5 | 25 | 4 | Continue |
| 6 | 36 | 1 | Continue |
| 7 | 49 | 0 | Set false and break |

Output: Not Prime

### M016 — Incorrect Boolean Initialization

Incorrect:

`boolean isPrime = false;`

Correct:

`boolean isPrime = true;`

Initially, assume that the number is prime. Change the flag to false only when a divisor is found.

Initializing the flag to false causes even prime numbers to be classified as non-prime.

### Why Use Less Than or Equal To?

For input 49, its square root is 7.

Using a strict less-than condition would skip 7 and incorrectly classify 49 as prime.

Therefore, the square root itself must be included.

### Break vs Continue

- break: Terminates the entire loop.
- continue: Skips the remaining statements in the current iteration and proceeds to the next iteration.

### Performance Comparison

| Approach | Best Case | Worst Case | Auxiliary Space |
|---|---|---|---|
| Trial division | O(1) | O(n) | O(1) |
| Square-root optimization | O(1) | O(√n) | O(1) |

For input 97:

- Original approach: 95 divisor checks.
- Optimized approach: 8 divisor checks.
- Reduction: approximately 91.58%.

### Important Java Edge Case

For large integer inputs, i × i can overflow.

An overflow-safe alternative is:

`i <= a / i`

### Key Learnings

- Mathematical reasoning can improve algorithm complexity.
- Boolean flags represent conditions more clearly than counters.
- Correct initialization is essential.
- Boundary conditions must include perfect-square divisors.
- Optimization reduces the number of iterations without requiring additional data structures.
